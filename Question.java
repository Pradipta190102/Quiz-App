
public class Question {
   
    private int seq;
    private String Question;
    private int op1;
    private int op2;
    private int op3;
    private int op4;
    private int answer;
    public Question(int seq, String question, int op1, int op2, int op3, int op4, int answer) {
        this.seq = seq;
        Question = question;
        this.op1 = op1;
        this.op2 = op2;
        this.op3 = op3;
        this.op4 = op4;
        this.answer = answer;
    }
    public int getSeq() {
        return seq;
    }
    public void setSeq(int seq) {
        this.seq = seq;
    }
    public String getQuestion() {
        return Question;
    }
    public void setQuestion(String question) {
        Question = question;
    }
    public int getOp1() {
        return op1;
    }
    public void setOp1(int op1) {
        this.op1 = op1;
    }
    public int getOp2() {
        return op2;
    }
    public void setOp2(int op2) {
        this.op2 = op2;
    }
    public int getOp3() {
        return op3;
    }
    public void setOp3(int op3) {
        this.op3 = op3;
    }
    public int getOp4() {
        return op4;
    }
    public void setOp4(int op4) {
        this.op4 = op4;
    }
    public int getAnswer() {
        return answer;
    }
    public void setAnswer(int answer) {
        this.answer = answer;
    }

}
