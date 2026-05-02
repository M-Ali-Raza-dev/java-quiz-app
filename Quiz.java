import java.util.Scanner;

public class Quiz {
    static String[][] Q = {
        {"Capital of France?", "1) Berlin", "2) Paris", "3) Madrid", "4) Rome", "2"},
        {"2 + 2 * 2 = ?",       "1) 8",      "2) 6",     "3) 4",      "4) 12",  "2"},
        {"Largest planet?",     "1) Earth",  "2) Mars",  "3) Jupiter","4) Venus","3"},
        {"HTML stands for?",    "1) HyperText Markup Lang", "2) Hot Mail", "3) High Text Mode", "4) None", "1"},
        {"Inventor of Java?",   "1) Gosling","2) Ritchie","3) Torvalds","4) Hopper","1"}
    };

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int score = 0;
        for (String[] q : Q) {
            System.out.println("\n" + q[0]);
            for (int i = 1; i <= 4; i++) System.out.println("  " + q[i]);
            System.out.print("Answer (1-4): ");
            String a = sc.nextLine().trim();
            if (a.equals(q[5])) { score++; System.out.println("Correct!"); }
            else System.out.println("Wrong. Correct: " + q[5]);
        }
        System.out.println("\nFinal score: " + score + "/" + Q.length);
    }
}