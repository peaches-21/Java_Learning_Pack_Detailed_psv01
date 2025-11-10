// Definition (detailed):
// A class defines state (fields) and behavior (methods). Objects (instances) are created from classes and hold instance-specific state.
// Good class design encapsulates internal data and exposes well-defined operations via methods and properties.
//
// Example:
public class ClassesObjects {
    static class Person { String name; int age; Person(String n,int a){name=n;age=a;} }
    public static void main(String[] args){ Person p = new Person("Priyanka",28); System.out.println(p.name+" - "+p.age); }
}
/* Expected Output:
Priyanka - 28
*/