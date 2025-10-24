import java.util.*;

class Question {
    String question;
    String[] options;
    int answer;

    Question(String question, String[] options, int answer) {
        this.question = question;
        this.options = options;
        this.answer = answer;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // List of questions
        List<Question> quiz = new ArrayList<>();
        quiz.add(new Question("Which language is used for Android development?",
                              new String[]{"Python", "Java", "C++", "HTML"}, 2));
        quiz.add(new Question("Which keyword is used to inherit a class in Java?",
                              new String[]{"extends", "implements", "inherits", "super"}, 1));
        quiz.add(new Question("What is JVM?",
                              new String[]{"Java Virtual Machine", "Java Very Much", "Java Verified Module", "None"}, 1));
        quiz.add(new Question("Which data type is used to store decimal numbers?",
                              new String[]{"int", "double", "char", "boolean"}, 2));
        quiz.add(new Question("What is the size of int in Java?",
                              new String[]{"2 bytes", "4 bytes", "8 bytes", "Depends on system"}, 2));

        int score = 0;

        System.out.println("=== Welcome to the Java Quiz App ===\n");

        for (int i = 0; i < quiz.size(); i++) {
            Question q = quiz.get(i);
            System.out.println((i + 1) + ". " + q.question);
            for (int j = 0; j < q.options.length; j++) {
                System.out.println("   " + (j + 1) + ". " + q.options[j]);
            }

            System.out.print("Your answer (1-4): ");
            int userAns = sc.nextInt();

            if (userAns == q.answer) {
                System.out.println("Correct!\n");
                score++;
            } else {
                System.out.println("Wrong! Correct answer: " + q.options[q.answer - 1] + "\n");
            }
        }

        System.out.println("=== Quiz Completed ===");
        System.out.println("Your Score: " + score + "/" + quiz.size());
        sc.close();
    }
}
