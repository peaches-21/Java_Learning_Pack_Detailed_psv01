// Definition (detailed):
// Small project combining basics: input/output, loops, conditionals, and random numbers.
// Projects consolidate conceptual understanding and demonstrate program flow and user interaction.
//
// Example (simple):
import java.util.Scanner;
import java.util.Random;
public class NumberGuessingGame {
    public static void main(String[] args) {
        Random r = new Random();
        int secret = r.nextInt(10) + 1;
        Scanner sc = new Scanner(System.in);
        System.out.println("Guess a number (1-10):");
        int guess = sc.nextInt();
        if(guess==secret) System.out.println("Correct!"); else System.out.println("Wrong, secret was: " + secret);
        sc.close();
    }
}
/* Expected Output: (interactive - example)
Guess a number (1-10):
(Correct! or Wrong, secret was: X)
*/