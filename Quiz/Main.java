import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Quiz quiz = new Quiz();

        quiz.addQuestion(
                new TrueFalseQuestion(
                        "Java é uma linguagem orientada a objetos?",
                        "true"
                )
        );

        quiz.addQuestion(
                new TrueFalseQuestion(
                        "Python é um banco de dados?",
                        "false"
                )
        );

        quiz.addQuestion(
                new MultipleChoiceQuestion(
                        "Qual linguagem é usada no desenvolvimento Android?",
                        "A",
                        "Java",
                        "HTML",
                        "CSS",
                        "Photoshop"
                )
        );

        quiz.addQuestion(
                new MultipleChoiceQuestion(
                        "Qual empresa criou o Java?",
                        "B",
                        "Microsoft",
                        "Sun Microsystems",
                        "Google",
                        "Apple"
                )
        );

        System.out.println("=== QUIZ ===\n");

        for (int i = 0; i < quiz.getQuestionCount(); i++) {

            Question question = quiz.getQuestion(i);

            question.showQuestion();

            System.out.print("Sua resposta: ");
            String userAnswer = scanner.nextLine();

            if (question.checkAnswer(userAnswer)) {
                System.out.println("Resposta correta!\n");
            } else {
                System.out.println("Resposta incorreta!\n");
            }
        }

        scanner.close();
    }
}