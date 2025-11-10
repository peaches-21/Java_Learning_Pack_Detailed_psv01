// Definition (detailed):
// Java supports rectangular multi-dimensional arrays (e.g., int[][]). They represent matrices or grids with fixed row/column sizes.
// Access via multiple indices and iterate with nested loops.
// Alternative: jagged arrays for rows with varying lengths.
//
// Example:
public class MultiDimensionalArray {
    public static void main(String[] args){
        int[][] m = {{1,2},{3,4}};
        for(int i=0;i<m.length;i++){ for(int j=0;j<m[i].length;j++) System.out.println(m[i][j]); }
    }
}
/* Expected Output:
1
2
3
4
*/