// Definition (detailed):
// Define custom exceptions by extending Exception or RuntimeException to signal domain-specific errors.
// Include informative messages and consider chaining via constructors that accept cause.
//
// Example:
class MyException extends Exception { MyException(String m){ super(m); } }
public class CustomException { public static void main(String[] args){ try{ throw new MyException("oops"); } catch(MyException e){ System.out.println(e.getMessage()); } } }
/* Expected Output:
oops
*/