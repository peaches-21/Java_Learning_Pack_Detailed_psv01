// Definition (detailed):
// Small banking demo illustrating OOP: encapsulation, stateful objects, and simple operations like deposit/withdraw.
// Projects bring together design and implementation concerns such as validation and state management.
//
// Example (simplified):
public class SimpleBankingApp {
    static class Account { private double bal; Account(double b){bal=b;} void deposit(double v){bal+=v;} double balance(){return bal;} }
    public static void main(String[] args){ Account a=new Account(100); a.deposit(50); System.out.println(a.balance()); }
}
/* Expected Output:
150.0
*/