import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
public class OnlineQuizApp {
    static class Question {
        String question;
        String[] options;
        int correctAnswer; // index (1-based)
        Question(String question, String[] options, int correctAnswer) {
            this.question = question;
            this.options = options;
            this.correctAnswer = correctAnswer;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Question> quiz = new ArrayList<>();
        quiz.add(new Question(
                "1. What are Java loops used for?",
                new String[]{"Decision making", "Repeated execution", "Exception handling", "File handling"},
                2
        ));
        quiz.add(new Question(
                "2. What is an enhanced for-loop?",
                new String[]{"Loop with index", "Loop for collections", "Infinite loop", "While loop"},
                2
        ));
        quiz.add(new Question(
                "3. Which class is used to take user input?",
                new String[]{"System", "Scanner", "Input", "Reader"},
                2
        ));
        quiz.add(new Question(
                "4. How is switch-case different from if-else?",
                new String[]{"Faster execution", "Multiple conditions", "Better readability", "All of the above"},
                4
        ));
        quiz.add(new Question(
                "5. What is ArrayList?",
                new String[]{"Fixed array", "Resizable array", "Map", "Set"},
                2
        ));
        int score = 0;
        System.out.println("=================================");
        System.out.println("      WELCOME TO JAVA QUIZ       ");
        System.out.println("=================================");
        for (Question q : quiz) {
            System.out.println("\n" + q.question);
            for (int i = 0; i < q.options.length; i++) {
                System.out.println((i + 1) + ". " + q.options[i]);
            }
            System.out.print("Enter your answer (1-4): ");
            int userAnswer = sc.nextInt();
            if (userAnswer == q.correctAnswer) {
                System.out.println(" Correct!");
                score++;
            } else {
                System.out.println(" Wrong! Correct answer is option " + q.correctAnswer);
            }
        }   
        System.out.println("\n=================================");
        System.out.println("            QUIZ RESULT          ");
        System.out.println("=================================");
        System.out.println("Total Questions : " + quiz.size());
        System.out.println("Correct Answers : " + score);
        System.out.println("Score           : " + score + "/" + quiz.size());
        if (score == quiz.size()) {
            System.out.println(" Excellent Performance!");
        } else if (score >= quiz.size() / 2) {
            System.out.println(" Good Job!");
        } else {
            System.out.println(" Keep Practicing!");
        }
        sc.close();
    }
}