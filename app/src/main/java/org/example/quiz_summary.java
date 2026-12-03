package org.example;
public class quiz_summary {
    
    // vars
    int question_count; 
    int storedCount;
    Question[] given_questions;
    Difficulty[] question_difficulties;
    int[] user_selection;
    int[] correct_answer;

    //determines if user passed or failed, then call print summary
    public void create_summary() {
        int total_quiz_score = 0;
        String status;

        //calcualte total score
        for (int x=0; x<question_count;x++) {
            if (user_selection[x] == correct_answer[x]) {
                total_quiz_score++;
            }
        }
        
        //Check if score is more than 50%, IF SO PASS
        double percentage = (double) total_quiz_score / question_count;
        p(""+(percentage*100));
        if ((percentage*100) > 50) {
            status = "PASS";
        } else {
            status = "FAIL";
        }

        //print call
        printSummary(status);
        return;
    }

    //Print statements for each question
    private void printSummary(String status) {
        p("----- Quiz Summary -----");

        //per question displays wether correct or wrong
        for (int i = 0; i < question_count; i++) {
            p("Question " + (i+1) + ": \n" + given_questions[i]);
            String[] answers = given_questions[i].getanswerList();
            p("You Selected,\n " + answers[user_selection[i]]);
            p("");
            if (user_selection[i] == correct_answer[i]) {
                p("Correct!");
            } else {
                p("Incorrect.");
                if (correct_answer[i] >= 0 && correct_answer[i] < answers.length) {
                    p("The correct answer was,");
                    p(answers[correct_answer[i]]);
                }
            }
            p("");
        }
        //prints whether user passed of failed
        p("Result: " + status);
    }

    //shorthand print statment
    private void p(String message) {
        System.out.println(message);
    }

    // FUNDAMENTAL, SETS SIZE OF ALL STORED DATA TO QUESTION CT
    public void setQuestionCount(int count) {
        question_count = count;

        given_questions = new Question[count];
        question_difficulties= new Difficulty[count];
        user_selection = new int[count];
        correct_answer = new int[count];

        storedCount=0;
        return;
    }

    //takes information from main about the given questions
    public void setQuestionResult(Question question, Difficulty level,int user_response, int correct) {
        if (storedCount >= question_count) {
            System.out.println("Error with question count, cannot store result");
            return;
        }
        given_questions[storedCount] = question;
        question_difficulties[storedCount] = level;
        user_selection[storedCount] = user_response;
        correct_answer[storedCount] = correct;

        //preps for next
        storedCount++;
    }


}
