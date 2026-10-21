
import java.util.Scanner;

public class Main {

    enum Difficulty {
        EASY, MEDIUM, HARD
    }

    static final int TOTAL_QUESTIONS = 5;
    static final int PASS_SCORE = 3;

    // Move difficulty up after a correct answer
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

    // Move difficulty down after an incorrect answer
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

    // Run a five-question quiz
    public static boolean startQuiz(Scanner scanner, int chapter) {

        Difficulty level = Difficulty.MEDIUM;
        int score = 0;

        System.out.println("\nChapter " + chapter + " Quiz");
        System.out.println("Starting difficulty: MEDIUM");

        for (int k = 1; k <= TOTAL_QUESTIONS; k++) {

            System.out.println("\nQuestion " + k + " of 5");
            System.out.println("Current difficulty: " + level);

            // Version 0:
            // Same question sequence for repeated attempts.
            // Actual question text can be connected later.

            System.out.print("Was the answer correct? (y/n): ");
            String answer = scanner.nextLine().trim();

            while (!answer.equalsIgnoreCase("y")
                    && !answer.equalsIgnoreCase("n")) {
                System.out.print("Enter y or n: ");
                answer = scanner.nextLine().trim();
            }

            if (answer.equalsIgnoreCase("y")) {

                score++;
                System.out.println("Correct answer!");

                level = increaseLevel(level);

            } else {

                System.out.println("Incorrect answer.");

                level = decreaseLevel(level);
            }

            System.out.println("Score: " + score);
            System.out.println("Next difficulty: " + level);
        }

        // Quiz ends only after all five questions
        System.out.println("\n==========================");
        System.out.println("Quiz Completed!");
        System.out.println("Final Score: " + score + "/5");

        if (score >= PASS_SCORE) {

            System.out.println("PASS!");
            System.out.println(
                "Chapter " + (chapter + 1) + " unlocked!"
            );

            return true;

        } else {

            System.out.println("FAIL!");
            System.out.println(
                "Please return to Chapter " + chapter
                + " and review the reading."
            );

            return false;
        }
    }

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        int chapter = 1;

        System.out.println("Adaptive Reading Quiz System");

        while (true) {

            System.out.println("\nRead Chapter " + chapter);
            System.out.print(
                "Finished reading? Start quiz? (y/n): "
            );

            String choice = scanner.nextLine().trim();

            if (!choice.equalsIgnoreCase("y")) {
                System.out.println("Session ended.");
                break;
            }

            boolean passed = startQuiz(scanner, chapter);

            if (passed) {
                chapter++;
            }

            // If failed, chapter remains unchanged.
            // The student must review the same chapter.
        }

        scanner.close();
    }
}
