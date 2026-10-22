public class quiz_summary {
    
    String[] given_questions;
    int[] question_points;

    //prints out a summary of the users quiz result
    public void quiz_summary() {
        int total_quiz_score = 0;
        int question_count = getQuestionCount();
        String status;

        //calcualte total score
        for (int x=0; x>question_count;x++) {
            total_quiz_score =+ question_points[x];
        }
        
        //Check if score is more than 50%, IF SO PASS
        if (((total_quiz_score / question_count)*100) > 50) {
            status = "PASS";
        } else {
            status = "FAIL";
        }

        //Print statement for each question
        for (int x=0;x<question_count;x++) {
            //get question
            System.out.println(given_questions[x]);
            //get question difficuty
            System.out.println("");

            //get result of question
            if (question_points[x] == 1) {
                System.out.println("Correct");
            } else {
                System.out.println("Wrong");
            }
        }
        System.out.println(total_quiz_score);
        System.out.println(status);


        return;
    }

    // returns total question count
    // doesnt really matter at the moment until we scale questions based on chapter 
    private int getQuestionCount() {
        int count = 5; //update later
        return count;
    }

    // method takes array of Strings containing the questions
    private void getQuestions(String[] questions) {
        given_questions = questions;
        return;
    }

    // method takes array of ONLY 1 or 0
    // 1 if point given | 0 if no point
    private void getQuestionPoints(int[] credit) {
        question_points = credit;
        return;
    }

}
