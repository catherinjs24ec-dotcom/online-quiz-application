import java.util.Scanner;

public class OnlineQuiz {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name;
        int score = 0;
        char answer;

        String[] questions = {
            "Which keyword is used to create a class in Java?",
            "Which method is the entry point of Java?",
            "Which data type stores true or false?",
            "Which symbol is used to end a Java statement?",
            "Which company originally developed Java?"
        };

        char[] correctAnswers = {'B', 'A', 'C', 'D', 'B'};

        String[][] options = {
            {"A. function", "B. class", "C. create", "D. object"},
            {"A. main()", "B. start()", "C. run()", "D. execute()"},
            {"A. int", "B. char", "C. boolean", "D. float"},
            {"A. :", "B. ,", "C. .", "D. ;"},
            {"A. Microsoft", "B. Sun Microsystems",
             "C. Apple", "D. IBM"}
        };

        System.out.println("===== ONLINE QUIZ APPLICATION =====");

        System.out.print("Enter your name: ");
        name = sc.nextLine();

        System.out.println("\nWelcome " + name + "!");
        System.out.println("Answer the following questions.\n");

        for (int i = 0; i < questions.length; i++) {

            System.out.println("Q" + (i + 1) + ". " + questions[i]);

            for (int j = 0; j < 4; j++) {
                System.out.println(options[i][j]);
            }

            System.out.print("Enter your answer (A/B/C/D): ");
            answer = sc.next().toUpperCase().charAt(0);

            if (answer == correctAnswers[i]) {
                System.out.println("Correct Answer!\n");
                score++;
            } else {
                System.out.println("Wrong Answer!");
                System.out.println("Correct answer: "
                        + correctAnswers[i] + "\n");
            }
        }

        double percentage =
                (score * 100.0) / questions.length;

        System.out.println("===== QUIZ RESULT =====");
        System.out.println("Student Name: " + name);
        System.out.println("Total Questions: " + questions.length);
        System.out.println("Correct Answers: " + score);
        System.out.println("Wrong Answers: "
                + (questions.length - score));
        System.out.println("Score: " + percentage + "%");

        if (percentage >= 80) {
            System.out.println("Excellent Performance!");
        } else if (percentage >= 50) {
            System.out.println("Good Performance!");
        } else {
            System.out.println("Keep Practicing!");
        }

        sc.close();
    }
}