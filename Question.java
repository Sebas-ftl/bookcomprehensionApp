import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Question { 
   private String question;
   private int canswerIndex;
   private String[] answerList;

   
   public Question(String question, int canswerIndex, String[] answerList) {
      this.question = question;
      this.canswerIndex = canswerIndex;
      this.answerList = answerList;
   }
   
   public String[] getanswerList() {
      return this.answerList;
   }
   
   public void setCorrectAnswer(int canswer) {
      this.canswerIndex = canswer;
   }

   public int getCorrectAnswerIndex() {
    return canswerIndex;
   }
   
    @Override
    public String toString() {
        return question;
    }

}
