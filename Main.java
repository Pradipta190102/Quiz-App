public class Main {
   public static void main(String[] args) {
      QuestionService questionService = new QuestionService();
      questionService.displayQuestions();
      int score = questionService.countScore();
      System.out.println("Your score is: " + score + " out of " + questionService.questions.length);
   }
}