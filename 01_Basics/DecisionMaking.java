// Definition (detailed):
// Decision-making constructs include if-else and switch. They allow conditional execution based on boolean expressions or matched values.
// Modern Java supports enhanced switch expressions and pattern matching in newer versions, making switch more expressive.
// Properly structuring conditions and handling default cases improves readability and correctness.
//
// Example:
public class DecisionMaking {
    public static void main(String[] args) {
        int x = 10;
        if (x % 2 == 0) System.out.println("Even"); else System.out.println("Odd");
        String fruit = "apple";
        switch(fruit) {
            case "apple": System.out.println("It's an apple"); break;
            default: System.out.println("Other"); break;
        }
    }
}
/* Expected Output:
Even
It's an apple
*/