public class Question {

    protected String statement;
    protected String answer;

    public Question(String statement, String answer) {
        this.statement = statement;
        this.answer = answer;
    }

    public String getStatement() {
        return statement;
    }

    public boolean checkAnswer(String userAnswer) {
        return answer.equalsIgnoreCase(userAnswer);
    }

    public void showQuestion() {
        System.out.println(statement);
    }

    @Override
    public String toString() {
        return "Question: " + statement;
    }
}