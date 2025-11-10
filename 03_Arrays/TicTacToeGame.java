// Definition (detailed):
// A small project using arrays and control flow to implement a basic tic-tac-toe board and win checks.
// Projects help integrate multiple topics: arrays, loops, conditionals, and input handling.
//
// Example (simplified, non-interactive demo):
public class TicTacToeGame {
    public static void main(String[] args){
        char[][] board = {{'X','O','X'},{'O','X',' '},{' ',' ','O'}};
        for(char[] row: board) System.out.println(java.util.Arrays.toString(row));
    }
}
/* Expected Output:
[X, O, X]
[O, X,  ]
[ ,  , O]
*/