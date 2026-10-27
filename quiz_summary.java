public class quiz_summary {
    
    int question_count; 

    //what needs to be stored?
    // summary should give the question, their choice, correct choice if wrong, total score, pass or fail
    int storedCount;

    Question[] given_questions;
    Main.Difficulty[] question_difficulties;
    int[] user_selection;
    int[] correct_answer;

    //prints out a summary of the users quiz result
    public void create_summary() {
        int total_quiz_score = 0;
        String status;

        //calcualte total score
        for (int x=0; x>question_count;x++) {
            if (user_selection[x] == correct_answer[x]) {
                total_quiz_score++;
            }
        }
        
        //Check if score is more than 50%, IF SO PASS
        if (((total_quiz_score / question_count)*100) > 50) {
            status = "PASS";
        } else {
            status = "FAIL";
        }
        printSummary(status);
        return;
    }

    private void printSummary(String status) {
        p("----- Quiz Summary -----");
        for (int i = 0; i < question_count; i++) {
            p("Question " + (i+1) + ": " + given_questions[i]);
            p("You Selected " + user_selection[i]);
            if (user_selection[i] == correct_answer[i]) {
                p("Correct!");
            } else {
                p("Incorrect, the correct answer was, \n " + correct_answer[i]);
            }
            p("");
        }
        p("Result: " + status);
    }

    private void p(String message) {
        System.out.println(message);
    }

    // FUNDAMENTAL, SETS SIZE OF ALL STORED DATA TO QUESTION CT
    public void setQuestionCount(int count) {
        question_count = count;

        given_questions = new Question[count];
        question_difficulties= new Main.Difficulty[count];
        user_selection = new int[count];
        correct_answer = new int[count];

        storedCount=0;
        return;
    }

    public void setQuestionResult(Question question, Main.Difficulty level,int user_response, int correct) {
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
