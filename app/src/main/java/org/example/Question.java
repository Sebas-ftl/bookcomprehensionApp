package org.example;

public class Question { 
   private final String question;
   private int answerIndex;
   private final String[] answerList;

   
   public Question(String question, int canswerIndex, String[] answerList) {
      this.question = question;
      this.answerIndex = canswerIndex;
      this.answerList = answerList;
   }
   
   public String[] getanswerList() {
      return this.answerList;
   }
   
   public void setCorrectAnswer(int answer) {
      this.answerIndex = answer;
   }

   public int getCorrectAnswerIndex() {
    return answerIndex;
   }
   
    @Override
    public String toString() {
        return question;
    }

}
