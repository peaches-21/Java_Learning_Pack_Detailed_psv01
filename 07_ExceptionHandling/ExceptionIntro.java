// Definition (detailed):
// Exceptions represent abnormal conditions that disrupt normal program flow. Java differentiates checked and unchecked exceptions.
// Checked exceptions must be declared or handled; unchecked (RuntimeException) need not. Design exception hierarchies thoughtfully.
//
// Example:
public class ExceptionIntro { public static void main(String[] args){ try{ int x = Integer.parseInt("a"); } catch(NumberFormatException e){ System.out.println("Parse error"); } } }
/* Expected Output:
Parse error
*/