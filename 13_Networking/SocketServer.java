// Definition (detailed):
// ServerSocket listens for incoming connections and spawns handlers. Handle clients concurrently in production.
// Properly close sockets and handle IOExceptions.
//
// Example (illustrative):
import java.net.*;
import java.io.*;
public class SocketServer { public static void main(String[] args) throws Exception{ try(ServerSocket ss=new ServerSocket(0)){ System.out.println("Listening on " + ss.getLocalPort()); } } }
/* Expected Output:
Listening on <port>
*/