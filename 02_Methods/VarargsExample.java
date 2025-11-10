// Definition (detailed):
// Varargs (ellipsis syntax) allow methods to accept variable number of arguments of a specified type.
// They are represented as arrays inside the method and must be the last parameter in the signature.
// Varargs improve API ergonomics for methods that accept flexible argument counts.
//
// Example:
public class VarargsExample {
    static int sum(int... nums){ int s=0; for(int n:nums) s+=n; return s; }
    public static void main(String[] args){ System.out.println(sum(1,2,3,4)); }
}
/* Expected Output:
10
*/