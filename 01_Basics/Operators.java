// Definition (detailed):
// Operators perform operations on operands. Java supports arithmetic, relational, logical, bitwise, assignment, and ternary operators.
// Operator precedence and associativity determine evaluation order; parentheses can override them.
// Knowing operator behavior (e.g., integer division vs floating point) prevents subtle bugs.
//
// Example:
public class Operators {
    public static void main(String[] args) {
        int a = 7, b = 2;
        System.out.println("a/b = " + (a/b)); // integer division
        System.out.println("a/(double)b = " + ((double)a/b)); // floating point
        System.out.println("a>b? " + (a>b ? "yes" : "no"));
    }
}
/* Expected Output:
a/b = 3
a/(double)b = 3.5
a>b? yes
*/