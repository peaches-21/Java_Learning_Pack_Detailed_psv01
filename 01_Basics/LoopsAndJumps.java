// Definition (detailed):
// Java loops: for, while, do-while enable repeated execution. foreach (enhanced for) iterates over collections/arrays.
// Jump statements break and continue alter loop flow. Use them sparingly for clarity.
// Ensure correct termination conditions to avoid infinite loops.
//
// Example:
public class LoopsAndJumps {
    public static void main(String[] args) {
        for(int i=0;i<3;i++) System.out.println("for:"+i);
        int j=0;
        while(j<2){ System.out.println("while:"+j); j++; }
        int k=0;
        do { System.out.println("do:"+k); k++; } while(k<1);
    }
}
/* Expected Output:
for:0
for:1
for:2
while:0
while:1
do:0
*/