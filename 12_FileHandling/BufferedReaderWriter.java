// Definition (detailed):
// BufferedReader and BufferedWriter wrap lower-level streams for efficient text I/O and provide convenient methods like readLine.
// Use try-with-resources to ensure closure and avoid resource leaks.
//
// Example:
import java.io.*;
public class BufferedReaderWriter { public static void main(String[] args) throws Exception{ try(BufferedWriter bw=new BufferedWriter(new FileWriter("/tmp/demo2.txt"))){ bw.write("hi\n"); } try(BufferedReader br=new BufferedReader(new FileReader("/tmp/demo2.txt"))){ System.out.println(br.readLine()); } } }
/* Expected Output:
hi
*/