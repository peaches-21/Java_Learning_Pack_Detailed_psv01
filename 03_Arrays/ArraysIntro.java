// Definition (detailed):
// Arrays store fixed-size sequences of elements of the same type. They provide indexed access and efficient memory layout.
// Java arrays are objects with a length property and runtime bounds checking.
// Use arrays for fixed-size collections; prefer Collections framework for dynamic needs.
//
// Example:
public class ArraysIntro {
    public static void main(String[] args){
        int[] a = {3,1,4};
        for(int i=0;i<a.length;i++) System.out.println(a[i]);
    }
}
/* Expected Output:
3
1
4
*/