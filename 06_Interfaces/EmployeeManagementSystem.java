// Definition (detailed):
// Small project demonstrating interfaces, collections, and simple CRUD behavior for employee records.
// Projects consolidate multiple concepts: OOP, collections, and simple business rules.
//
// Example (simplified):
import java.util.*;
public class EmployeeManagementSystem {
    static class Employee { int id; String name; Employee(int i,String n){id=i;name=n;} public String toString(){return id+":"+name;} }
    public static void main(String[] args){ List<Employee> list=new ArrayList<>(); list.add(new Employee(1,"A")); System.out.println(list); }
}
/* Expected Output:
[1:A]
*/