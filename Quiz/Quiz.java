import java.util.ArrayList;
import java.util.Random;

public class Quiz {

    private ArrayList<Question> questions;

    public Quiz() {
        questions = new ArrayList<Question>();
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void showAllQuestions() {

        for (Question question : questions) {
            question.showQuestion();
            System.out.println();
        }
    }

    public void checkQuestionAnswer(int index, String answer) {

        if (questions.get(index).checkAnswer(answer)) {
            System.out.println("Resposta correta!");
        } else {
            System.out.println("Resposta incorreta!");
        }
    }

    public void randomQuestion() {

        Random random = new Random();

        int index = random.nextInt(questions.size());

        System.out.println("\nQuestão aleatória:");

        questions.get(index).showQuestion();
    }

    public Question getQuestion(int index) {
        return questions.get(index);
    }

    public int getQuestionCount() {
        return questions.size();
    }
}