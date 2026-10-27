
import java.util.Scanner;
import java.io.File;

public class Main {

    enum Difficulty {
        EASY, MEDIUM, HARD
    }

    static final int TOTAL_QUESTIONS = 5;
    static final int PASS_SCORE = 3;

    // Increase difficulty after a correct answer
    public static Difficulty increaseLevel(Difficulty level) {
        switch (level) {
            case EASY:
                return Difficulty.MEDIUM;
            case MEDIUM:
                return Difficulty.HARD;
            case HARD:
                return Difficulty.HARD;
            default:
                return level;
        }
    }

    // Decrease difficulty after an incorrect answer
    public static Difficulty decreaseLevel(Difficulty level) {
        switch (level) {
            case HARD:
                return Difficulty.MEDIUM;
            case MEDIUM:
                return Difficulty.EASY;
            case EASY:
                return Difficulty.EASY;
            default:
                return level;
        }
    }

    // Run a five-question adaptive quiz
    public static boolean startQuiz(Scanner scanner, int chapter) {

        quiz_summary summ = new quiz_summary();

        summ.setQuestionCount(TOTAL_QUESTIONS);
        Difficulty level = Difficulty.MEDIUM;
        int score = 0;

        System.out.println("\nChapter " + chapter + " Quiz");
        System.out.println("Starting difficulty: " + level);

        for (int k = 1; k <= TOTAL_QUESTIONS; k++) {

            System.out.println("\nQuestion " + k + " of "
                    + TOTAL_QUESTIONS);
            System.out.println("Current difficulty: " + level);

            Question currentQuestion = Version0IO.pickQuestion(level);

            if (currentQuestion == null) {
                System.out.println("No question available for " + level);
                return false;
            }

            // Display the question
            System.out.println(currentQuestion);

            // Display answer choices
            String[] answers = currentQuestion.getanswerList();

            if (answers == null || answers.length == 0) {
                System.out.println("No answer choices available.");
                return false;
            }

            for (int i = 0; i < answers.length; i++) {
                System.out.println((i + 1) + ". " + answers[i]);
            }

            // Get student's answer
            int studentAnswer;

            while (true) {
                System.out.print("\nEnter your answer (1-"
                        + answers.length + "): ");

                String input = scanner.nextLine().trim();

                try {
                    studentAnswer = Integer.parseInt(input);

                    if (studentAnswer >= 1
                            && studentAnswer <= answers.length) {
                        break;
                    }

                    System.out.println("Invalid choice. Try again.");

                } catch (NumberFormatException e) {
                    System.out.println("Please enter a valid number.");
                }
            }

            // Convert 1-based user input to zero-based index
            int selectedIndex = studentAnswer - 1;

            // Get the correct answer index from Question.java
            int correctIndex = currentQuestion.getCorrectAnswerIndex();

            //add to quiz summary
            summ.setQuestionResult(currentQuestion, level, selectedIndex ,correctIndex);

            // Automatically check the answer
            if (selectedIndex == correctIndex) {

                score++;
                System.out.println("\nCorrect answer!");

                level = increaseLevel(level);

            } else {

                System.out.println("\nIncorrect answer.");

                if (correctIndex >= 0
                        && correctIndex < answers.length) {
                    System.out.println("Correct answer: "
                            + answers[correctIndex]);
                }

                level = decreaseLevel(level);
            }

            System.out.println("Score: " + score);
            System.out.println("Next difficulty: " + level);
        }

        // Final quiz result
        System.out.println("\nFinal Score: "
                + score + "/" + TOTAL_QUESTIONS);

        summ.create_summary();

        if (score >= PASS_SCORE) {

            System.out.println("PASS!");
            System.out.println("Chapter "
                    + (chapter + 1) + " unlocked!");

            return true;

        } else {

            System.out.println("FAIL!");
            System.out.println("Please return to Chapter "
                    + chapter + " and review the reading.");

            return false;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        int chapter = 1;

        System.out.println("Adaptive Reading Quiz System");

        // Load questions
        Version0IO.intakeQuestions("Question_Bank.txt");

        while (true) {

            String chapterFile = "Chapter_" + chapter
                    + "_SherlockStudy.txt";

            File file = new File(chapterFile);

            if (!file.exists()) {
                System.out.println("\nNo more chapters available.");
                System.out.println("Session completed!");
                break;
            }

            System.out.println("\nRead Chapter " + chapter);

            Version0IO.intakeChapter(chapterFile);

            System.out.print(
                    "\nFinished reading? Start quiz? (y/n): ");

            String choice = scanner.nextLine().trim();

            if (!choice.equalsIgnoreCase("y")) {
                System.out.println("Session ended.");
                break;
            }

            boolean passed = startQuiz(scanner, chapter);

            if (passed) {
                chapter++;
            }

            // If failed, repeat the same chapter
        }

        scanner.close();
    }
}
