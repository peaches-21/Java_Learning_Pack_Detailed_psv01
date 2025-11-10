// Definition (detailed):
// java.io and java.nio packages provide classes for file I/O. Use buffered streams for efficiency and close resources via try-with-resources.
// Proper exception handling and encoding awareness are essential for robust file handling.
//
// Example:
import java.io.*;
public class FileReadWrite { public static void main(String[] args) throws Exception{ try(Writer w=new FileWriter("/tmp/demo.txt")){ w.write("hello"); } try(BufferedReader r=new BufferedReader(new FileReader("/tmp/demo.txt"))){ System.out.println(r.readLine()); } } }
/* Expected Output:
hello
*/