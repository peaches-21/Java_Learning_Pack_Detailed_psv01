// Definition (detailed):
// java.net.Socket implements client-side TCP connections. Use InputStream/OutputStream to send/receive data.
// Be mindful of blocking I/O and consider timeouts and resource closure.
//
// Example (illustrative - may require server):
import java.net.*;
import java.io.*;
public class SocketClient { public static void main(String[] args) throws Exception{ try(Socket s=new Socket("example.com",80)){ System.out.println("Connected"); } catch(Exception e){ System.out.println("Could not connect: " + e.getMessage()); } } }
/* Expected Output:
Connected (or Could not connect: ...)
*/