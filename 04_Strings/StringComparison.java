// Definition (detailed):
// Compare strings with equals or compareTo; == checks reference equality. Understand interning and when equalsIgnoreCase applies.
// String immutability means methods like replace return new strings; preserve references accordingly.
//
// Example:
public class StringComparison {
    public static void main(String[] args){
        String a = new String("x");
        String b = "x";
        System.out.println(a.equals(b)); // true
        System.out.println(a==b); // usually false
    }
}
/* Expected Output:
true
false
*/