
    import java.util.*;

    class Question {
    String questionText;
    String[] options;
    int correctOption; // index (1-based)

    // Constructor
    public Question(String questionText, String[] options, int correctOption) {
        this.questionText = questionText;
        this.options = options;
        this.correctOption = correctOption;
    }

    // Ask question to user
    public boolean askQuestion(Scanner sc) {
        System.out.println("\n" + questionText);
        for (int i = 0; i < options.length; i++) {
            System.out.println((i+1) + ". " + options[i]);
        }
        System.out.print("Your Answer (1-" + options.length + "): ");
        int userAnswer = sc.nextInt();

        return userAnswer == correctOption;
    }
}

public class QuizApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // 1. Create quiz questions
        List<Question> questions = new ArrayList<>();
        questions.add(new Question("What is the capital of India?",
                new String[]{"Delhi", "Mumbai", "Kolkata", "Chennai"}, 1));
        questions.add(new Question("Which language is used for Android App Development?",
                new String[]{"Python", "Java", "C++", "HTML"}, 2));
        questions.add(new Question("2 + 2 = ?",
                new String[]{"3", "4", "5", "6"}, 2));
                questions.add(new Question("Who is known as the father of the computer?",
                new String[]{"Thomas Edison", "Albert Einstein", "Charles Babbage", "Isaac Newton"}, 3));
        questions.add(new Question("Which planet is known as the Red Planet?",
                new String[]{"Earth", "Venus", "Jupiter", "Mars"}, 4));
        questions.add(new Question("In Java, which keyword is used to inherit a class?",
                new String[]{"super", "this", "extends", "implements"}, 3));
        questions.add(new Question("Which is the National Animal of India?",
                new String[]{"Elephant", "Tiger", "Lion", "Leopard"}, 2));
        questions.add(new Question("Shortcut key to copy in Windows?",
                new String[]{"Ctrl + V", "Ctrl + C", "Ctrl + X", "Ctrl + Z"}, 2));
        questions.add(new Question("What is the square root of 16?",
                new String[]{"2", "3", "4", "5"}, 3));
        questions.add(new Question("Java was developed by which company?",
                new String[]{"Microsoft", "Sun Microsystems", "Google", "IBM"}, 2));

        int score = 0;

        // 2. Ask questions
        System.out.println("=== Welcome to the Quiz App ===");
        for (Question q : questions) {
            if (q.askQuestion(sc)) {
                System.out.println("✅ Correct!");
                score++;
            } else {
                System.out.println("❌ Wrong Answer!");
            }
        }

        // 3. Show result
        System.out.println("\n=== Quiz Finished ===");
        System.out.println("Your Score: " + score + " out of " + questions.size());
    }
}

