package org.example;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.BorderPane;
import javafx.geometry.Insets;
import javafx.scene.layout.VBox;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import java.nio.file.Path;
import java.util.Optional;


public class QuizView {
    private int questionCount = 1;
    private Question currentQuestion;
    private Difficulty level = Difficulty.MEDIUM;
    private static final int MAX_QUESTIONS = 5;
    private int correctQuestionCount = 0;

    public Scene getScene(Stage primaryWindow, int chapterCount, Book selectedbook, Scene previouScene, Scene mainScene, int currentChapter) {
        level = Difficulty.MEDIUM;
        Path path1 = Path.of("..","app", "data", "questions", selectedbook.getTitle(), "Question_BankChap" + currentChapter + ".txt");
        Version0IO.intakeQuestions(path1.toFile());
        currentQuestion = Version0IO.pickQuestion(level);

        ToggleGroup group = new ToggleGroup();
        BorderPane root = new BorderPane();
        root.getStyleClass().add("cozy-root");
        Text title = new Text("Chapter Quiz");
        title.getStyleClass().add("section-title");
        BorderPane header = new BorderPane(title);
        header.getStyleClass().add("top-bar");
        root.setTop(header);

        VBox contentBox = new VBox(22);
        contentBox.setAlignment(Pos.CENTER_LEFT);
        contentBox.setPadding(new Insets(36));
        contentBox.getStyleClass().add("page-card");
        contentBox.setMaxWidth(900);

        Button submitQuestion = new Button("Submit Question");
        submitQuestion.getStyleClass().add("primary-button");
        RadioButton[] answerList = initAnswers(currentQuestion);

        Label questionText = new Label("Question " + questionCount + ": " + currentQuestion);
        questionText.setWrapText(true);
        questionText.getStyleClass().add("question-text");

        for(RadioButton radiobutton : answerList) {
            radiobutton.setToggleGroup(group);
            radiobutton.getStyleClass().add("question-choice");
        }

        contentBox.getChildren().add(questionText);

        for(RadioButton radiobutton : answerList) {
           contentBox.getChildren().add(radiobutton);
        }

        contentBox.getChildren().add(submitQuestion);

        submitQuestion.setOnAction(e -> {
                Toggle selected = group.getSelectedToggle();
                if (selected != null) {
                    RadioButton selectedRadio = (RadioButton) selected;
                    String label = selectedRadio.getText();
                    //Once User reaches end of the quiz, prompts user to go to quiz summary
                    if (questionCount >= MAX_QUESTIONS) {
                        ButtonType summaryButton = new ButtonType("View Summary", ButtonBar.ButtonData.OK_DONE);
                        Alert finished = new Alert(Alert.AlertType.INFORMATION);
                        finished.setTitle("Quiz Complete");
                        finished.setHeaderText("You completed the quiz!");
                        finished.getButtonTypes().setAll(summaryButton);
                        finished.initOwner(primaryWindow);
                        CozyTheme.apply(finished);
                        Optional<ButtonType> result = finished.showAndWait();
                        if (result.isPresent() && result.get() == summaryButton) {
                            QuizSummaryView summaryView = new QuizSummaryView();
                            updateQuizQuestion(questionText, label, answerList, group);
                            primaryWindow.setScene(
                                    summaryView.getScene(primaryWindow, MAX_QUESTIONS, correctQuestionCount,
                                            previouScene, mainScene, currentChapter, chapterCount, selectedbook)
                            );
                            return;
                        }

                    }
                    updateQuizQuestion(questionText, label, answerList, group);
                }
        });

        root.setCenter(contentBox);
        Scene scene = new Scene(root, 1280, 800);
        CozyTheme.apply(scene);
        return scene;
    }


    private void updateQuizQuestion(Label questionLabel, String selectedAnswer, RadioButton[] answerList, ToggleGroup group) {
        // Adjust level based on whether selectedAnswer is correct
        boolean correct = selectedAnswer.equals(currentQuestion.getanswerList()[currentQuestion.getCorrectAnswerIndex()]);
        questionCount++;
        if(correct) {
            level = QuizHelper.increaseLevel(level);
            correctQuestionCount++;
            System.out.println("Correct Answer");
        } else {
            level = QuizHelper.decreaseLevel(level);
            System.out.println("Wrong Answer");
        }

        currentQuestion = Version0IO.pickQuestion(level);

        questionLabel.setText("Question " + questionCount + ": " + currentQuestion);

        String[] newAnswers = currentQuestion.getanswerList();

        for (int i = 0; i < answerList.length; i++) {
            answerList[i].setText(newAnswers[i]);
            answerList[i].setSelected(false);
        }
        group.selectToggle(null);
    }

    public RadioButton[] initAnswers(Question currentQuestion) {
        RadioButton[] answerList = new RadioButton[4];
        for(int i = 0; i < answerList.length; i ++) {
            answerList[i] = new RadioButton(currentQuestion.getanswerList()[i]);
        }
        return answerList;
    }
}
