// Definition (detailed):
// Jagged arrays are arrays of arrays where each sub-array can have different lengths. Useful for irregular data like rows of varying size.
// They require separate allocation per row and indexing accordingly.
//
// Example:
public class JaggedArray {
    public static void main(String[] args){
        int[][] jag = new int[2][];
        jag[0] = new int[]{1,2};
        jag[1] = new int[]{3,4,5};
        for(int[] row: jag) System.out.println(java.util.Arrays.toString(row));
    }
}
/* Expected Output:
[1, 2]
[3, 4, 5]
*/