// Definition (detailed):
// Java programs accept command-line arguments via the main(String[] args) parameter. They are strings provided at program invocation.
// Parse and validate arguments carefully; provide usage messages for incorrect inputs.
// Command-line args are helpful for scripts, small tools, and passing configuration.
//
// Example:
public class CommandLineArgs {
    public static void main(String[] args) {
        if(args.length>0) System.out.println("First arg: " + args[0]); else System.out.println("No args");
    }
}
/* Expected Output:
(Depends on invocation) e.g., First arg: hello
*/