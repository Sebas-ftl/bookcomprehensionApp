import java.io.File;
import java.io.FileNotFoundException;
import java.io.Reader;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Version0IO {
    
  public static Question[] easyQuestions = new Question[5];
  public static Question[] mediumQuestions = new Question[5];
  public static Question[] hardQuestions = new Question[5];

  private static int easyIndex = 0;
  private static int mediumIndex = 0;
  private static int hardIndex = 0;
  private static String[] answerList = new String[4];

   public static void intakeQuestions(String fileName) {
   String difficulty = "";
   int answerIndex = 0; 
   int correctanswerIndex = -1;
   String[] completedList = new String[easyQuestions.length+mediumQuestions.length+hardQuestions.length];
    try {  
      BufferedReader questionInput = new BufferedReader(new FileReader(fileName));
      
      String line;
      while((line = questionInput.readLine()) != null) {
        if(line.equals("Easy") || line.equals("Medium") || line.equals("Hard")) {
           difficulty = line.trim();
        } else if(line.startsWith("Question")) {
           answerIndex = 0;
           if(difficulty.equals("Easy")) {
            easyQuestions[easyIndex] = new Question(line, correctanswerIndex, answerList = new String[4]);
           } else if(difficulty.equals("Medium")) {
           mediumQuestions[mediumIndex] = new Question(line, correctanswerIndex, answerList = new String[4]);
           } else if(difficulty.equals("Hard")) {
            hardQuestions[hardIndex] = new Question(line, -1, answerList = new String[4]);
           }
        } else if(line.startsWith("A") || line.startsWith("B") || line.startsWith("C") || line.startsWith("D")) {
           if(answerIndex < 4) {
            answerList[answerIndex] = line; 
            answerIndex++;
            } else if(line.trim().equals("A") || line.trim().equals("B") || line.trim().equals("C") || line.trim().equals("D") ) {
               pickCAIndex(difficulty, line);
            }
        }
        
      }
      easyIndex = 0;
      mediumIndex = 0;
      hardIndex = 0;
    } catch (IOException I) {
      System.out.println("File Not Found"); 
      easyIndex = 0;
      mediumIndex = 0;
      hardIndex = 0;
   }
   }
   
   public static void pickCAIndex(String difficulty, String letter) {
      if(difficulty.equals("Easy")) {
         if(letter.equals("A")) {
            easyQuestions[easyIndex].setCorrectAnswer(0);
         } else if(letter.equals("B")) {
            easyQuestions[easyIndex].setCorrectAnswer(1);
         } else if(letter.equals("C")) {
            easyQuestions[easyIndex].setCorrectAnswer(2);
         } else if(letter.equals("D")) {
            easyQuestions[easyIndex].setCorrectAnswer(3);
         }
         easyIndex++;
      } else if (difficulty.equals("Medium")) {
         if(letter.equals("A")) {
            mediumQuestions[mediumIndex].setCorrectAnswer(0);
         } else if(letter.equals("B")) {
            mediumQuestions[mediumIndex].setCorrectAnswer(1);
         } else if(letter.equals("C")) {
            mediumQuestions[mediumIndex].setCorrectAnswer(2);
         } else if(letter.equals("D")) {
            mediumQuestions[mediumIndex].setCorrectAnswer(3);
         }
         mediumIndex++;
      } else if (difficulty.equals("Hard")) {
         if(letter.equals("A")) {
            hardQuestions[hardIndex].setCorrectAnswer(0);
         } else if(letter.equals("B")) {
            hardQuestions[hardIndex].setCorrectAnswer(1);
         } else if(letter.equals("C")) {
            hardQuestions[hardIndex].setCorrectAnswer(2);
         } else if(letter.equals("D")) {
            hardQuestions[hardIndex].setCorrectAnswer(3);
         }
         hardIndex++;
      }
   }
   
   public static Question pickQuestion(Main.Difficulty level) {
   Question returnQuestion = new Question("placeholder", -1, answerList = new String[4]); 
      if(level == Main.Difficulty.EASY) {
         returnQuestion = easyQuestions[easyIndex];
         easyIndex++;
      } else if(level == Main.Difficulty.MEDIUM) {
         returnQuestion = mediumQuestions[mediumIndex];
         mediumIndex++;
      } else if(level == Main.Difficulty.HARD) {
         returnQuestion = hardQuestions[hardIndex];
         hardIndex++;
      }
      return returnQuestion;
   }
   
   public static void intakeChapter(String fileName) {
    try {  
      BufferedReader chapterInput = new BufferedReader(new FileReader(fileName));
      String line;
      while((line = chapterInput.readLine()) != null) {
         System.out.println(line);
      }   
    } catch (IOException I) {
      System.out.println("File Not Found"); 
   }
   
   }
   
}