
import java.util.Scanner;
public class QuestionService {
    Question[] questions = new Question[4];
    int[] userInputs = new int[4];

    public QuestionService() {
        // Initialize the questions array with sample questions
        questions[0] = new Question(1, "What is 0!?", 4, 3, 2, 1, 1);
        questions[1] = new Question(2, "What is 2 + 2?", 3, 4, 5, 6, 4);
        questions[2] = new Question(3, "What is largest even prime no?", 0, 3, 11, 2, 2);
        questions[3] = new Question(4, "What is floor value of pie?", 4, 3, 0, 1, 3);
    }
int i=0;
    public void displayQuestions() {
        for (Question question : questions) {
            System.out.println("Question: " + question.getQuestion());
            System.out.println("Options: ");
            System.out.println("1. " + question.getOp1());
            System.out.println("2. " + question.getOp2());
            System.out.println("3. " + question.getOp3());
            System.out.println("4. " + question.getOp4());
            System.out.println();   
            Scanner sc = new Scanner(System.in);
            System.out.print("Enter your answer (1-4): "); 
            userInputs[i] = sc.nextInt();
            i++;
        }
    }
    public int countScore() {
        int score = 0;
        for (int i = 0; i < questions.length; i++) {
            if (userInputs[i] == questions[i].getAnswer()) {
                score++;
            }
        }
        return score;
    }
}
