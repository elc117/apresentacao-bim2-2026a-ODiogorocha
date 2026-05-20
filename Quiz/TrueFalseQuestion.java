public class TrueFalseQuestion extends Question {

    public TrueFalseQuestion(String statement, String answer) {
        super(statement, answer);
    }

    @Override
    public void showQuestion() {
        System.out.println(statement + " (true/false)");
    }

    @Override
    public String toString() {
        return "True/False: " + statement;
    }
}