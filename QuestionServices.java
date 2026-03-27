import java.util.Scanner;

public class QuestionServices {

    Question[] questions = new Question[5];
    String[] selection = new String[5];

    public QuestionServices() {
        questions[0] = new Question(1, "Size of int", "2", "6", "8", "10", "16");
        questions[1] = new Question(2, "Size of double", "2", "6", "8", "10", "8");
        questions[2] = new Question(3, "Size of char", "2", "6", "8", "12", "6");
        questions[3] = new Question(4, "Size of float", "2", "4", "6", "8", "4");
        questions[4] = new Question(5, "Size of boolean", "1", "2", "3", "4", "2");
    }

    public void playQuiz() {

        int i = 0;
        for (Question q : questions) {
            System.out.println("Question No. " + q.getId());
            System.out.println(q.getQuestion());
            System.out.println(q.getOpt1());
            System.out.println(q.getOpt2());
            System.out.println(q.getOpt3());
            System.out.println(q.getOpt4());
            Scanner sc = new Scanner(System.in);
            selection[i] = sc.nextLine();
            i++;
        }

        for (String s : selection) {
            System.out.println(s);
        }
    }

    public void printScore() {
        int score = 0;

        for (int i = 0; i < questions.length; i++) {
            Question que = questions[i];
            String answer = que.getAnswer();
            String userAnswer = selection[i];

            if (answer.equals(userAnswer)) {
                score++;
            }
        }

        System.out.println("Your score is: " + score);
    }
}
