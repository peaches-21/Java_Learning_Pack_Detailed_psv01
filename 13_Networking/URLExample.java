// Definition (detailed):
// java.net.URL and HttpURLConnection allow basic HTTP interactions. Use higher-level libraries (HttpClient) for modern code.
// Handle streams, response codes, and character encoding explicitly.
//
// Example:
import java.net.*;
import java.io.*;
public class URLExample { public static void main(String[] args) throws Exception{ URL u=new URL("http://example.com"); try(BufferedReader br=new BufferedReader(new InputStreamReader(u.openStream()))){ System.out.println(br.readLine()); } } }
/* Expected Output:
(First line of example.com HTML)
*/