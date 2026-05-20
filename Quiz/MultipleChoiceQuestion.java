public class MultipleChoiceQuestion extends Question {

    private String optionA;
    private String optionB;
    private String optionC;
    private String optionD;

    public MultipleChoiceQuestion(
            String statement,
            String answer,
            String optionA,
            String optionB,
            String optionC,
            String optionD) {

        super(statement, answer);

        this.optionA = optionA;
        this.optionB = optionB;
        this.optionC = optionC;
        this.optionD = optionD;
    }

    @Override
    public void showQuestion() {

        System.out.println(statement);

        System.out.println("A) " + optionA);
        System.out.println("B) " + optionB);
        System.out.println("C) " + optionC);
        System.out.println("D) " + optionD);
    }

    @Override
    public String toString() {
        return "Multiple Choice: " + statement;
    }
}