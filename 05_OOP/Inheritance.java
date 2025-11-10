// Definition (detailed):
// Inheritance allows a class to derive from a superclass, inheriting fields and methods. Java supports single inheritance for classes.
// Use extends to inherit and override methods to change behavior; call super to access base-class members.
// Favor composition when inheritance doesn't model an 'is-a' relationship.
//
// Example:
public class Inheritance {
    static class Animal { void speak(){ System.out.println("..."); } }
    static class Dog extends Animal { void speak(){ System.out.println("Woof"); } }
    public static void main(String[] args){ new Dog().speak(); }
}
/* Expected Output:
Woof
*/