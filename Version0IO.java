
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Version0IO {

    // Store questions by difficulty
    public static Question[] easyQuestions = new Question[5];
    public static Question[] mediumQuestions = new Question[5];
    public static Question[] hardQuestions = new Question[5];

    // Indexes used when selecting questions
    private static int easyIndex = 0;
    private static int mediumIndex = 0;
    private static int hardIndex = 0;

    // Number of questions successfully loaded
    private static int easyCount = 0;
    private static int mediumCount = 0;
    private static int hardCount = 0;

    // Read questions from Question_Bank.txt
    public static void intakeQuestions(String fileName) {

        String difficulty = "";

        // Reset question arrays and counters
        easyQuestions = new Question[5];
        mediumQuestions = new Question[5];
        hardQuestions = new Question[5];

        easyCount = 0;
        mediumCount = 0;
        hardCount = 0;

        easyIndex = 0;
        mediumIndex = 0;
        hardIndex = 0;

        try (BufferedReader questionInput =
                new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = questionInput.readLine()) != null) {

                line = line.trim();

                // Ignore blank lines
                if (line.isEmpty()) {
                    continue;
                }

                // Identify difficulty section
                if (line.equalsIgnoreCase("Easy")
                        || line.equalsIgnoreCase("Medium")
                        || line.equalsIgnoreCase("Hard")) {

                    difficulty = line.toUpperCase();
                    continue;
                }

                if (difficulty.isEmpty()) {
                    throw new IOException(
                        "Missing difficulty heading before: " + line
                    );
                }

                // Current line contains the question
                String questionText = line;

                // Read the four answer choices
                String[] answerList = new String[4];

                for (int i = 0; i < 4; i++) {

                    String choice = questionInput.readLine();

                    // Skip empty lines between choices
                    while (choice != null && choice.trim().isEmpty()) {
                        choice = questionInput.readLine();
                    }

                    if (choice == null) {
                        throw new IOException(
                            "Missing answer choice for: " + questionText
                        );
                    }

                    choice = choice.trim();

                    // Validate A, B, C, D answer labels
                    char expectedLetter = (char) ('A' + i);

                    if (choice.length() < 2
                            || Character.toUpperCase(choice.charAt(0))
                                    != expectedLetter
                            || (choice.charAt(1) != '.'
                                    && choice.charAt(1) != ' ')) {

                        throw new IOException(
                            "Expected choice " + expectedLetter
                            + " for question: " + questionText
                            + " but found: " + choice
                        );
                    }

                    answerList[i] = choice;
                }

                // Read correct answer letter
                String correctLetter = questionInput.readLine();

                while (correctLetter != null
                        && correctLetter.trim().isEmpty()) {
                    correctLetter = questionInput.readLine();
                }

                if (correctLetter == null) {
                    throw new IOException(
                        "Missing correct answer for: " + questionText
                    );
                }

                correctLetter = correctLetter.trim().toUpperCase();

                int correctIndex;

                switch (correctLetter) {
                    case "A":
                        correctIndex = 0;
                        break;
                    case "B":
                        correctIndex = 1;
                        break;
                    case "C":
                        correctIndex = 2;
                        break;
                    case "D":
                        correctIndex = 3;
                        break;
                    default:
                        throw new IOException(
                            "Invalid correct answer: " + correctLetter
                            + " for question: " + questionText
                        );
                }

                // Create the Question object
                Question question = new Question(
                    questionText,
                    correctIndex,
                    answerList
                );

                question.setCorrectAnswer(correctIndex);

                // Store the question by difficulty
                switch (difficulty) {

                    case "EASY":

                        if (easyCount >= easyQuestions.length) {
                            throw new IOException(
                                "Too many EASY questions."
                            );
                        }

                        easyQuestions[easyCount] = question;
                        easyCount++;
                        break;

                    case "MEDIUM":

                        if (mediumCount >= mediumQuestions.length) {
                            throw new IOException(
                                "Too many MEDIUM questions."
                            );
                        }

                        mediumQuestions[mediumCount] = question;
                        mediumCount++;
                        break;

                    case "HARD":

                        if (hardCount >= hardQuestions.length) {
                            throw new IOException(
                                "Too many HARD questions."
                            );
                        }

                        hardQuestions[hardCount] = question;
                        hardCount++;
                        break;
                }
            }

            System.out.println("\nQuestions loaded successfully!");
            System.out.println("Easy questions: " + easyCount);
            System.out.println("Medium questions: " + mediumCount);
            System.out.println("Hard questions: " + hardCount);

        } catch (IOException e) {

            System.out.println(
                "Error loading questions: " + e.getMessage()
            );
        }
    }

    // Select the next question based on difficulty
    public static Question pickQuestion(Main.Difficulty level) {

        switch (level) {

            case EASY:

                if (easyCount == 0) {
                    return null;
                }

                if (easyIndex >= easyCount) {
                    easyIndex = 0;
                }

                return easyQuestions[easyIndex++];

            case MEDIUM:

                if (mediumCount == 0) {
                    return null;
                }

                if (mediumIndex >= mediumCount) {
                    mediumIndex = 0;
                }

                return mediumQuestions[mediumIndex++];

            case HARD:

                if (hardCount == 0) {
                    return null;
                }

                if (hardIndex >= hardCount) {
                    hardIndex = 0;
                }

                return hardQuestions[hardIndex++];

            default:
                return null;
        }
    }

    // Read and display chapter content
    public static void intakeChapter(String fileName) {

        try (BufferedReader chapterInput =
                new BufferedReader(new FileReader(fileName))) {

            String line;

            while ((line = chapterInput.readLine()) != null) {
                System.out.println(line);
            }

        } catch (IOException e) {

            System.out.println(
                "Error reading chapter: " + e.getMessage()
            );
        }
    }
}
