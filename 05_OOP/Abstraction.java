// Definition (detailed):
// Abstraction hides implementation details and presents a simplified interface. Abstract classes and interfaces help express abstractions.
// Use abstract classes for shared implementation and interfaces for capability contracts and multiple inheritance of types.
//
// Example:
public class Abstraction {
    abstract static class Shape { abstract double area(); }
    static class Circle extends Shape { double r; Circle(double r){this.r=r;} double area(){return Math.PI*r*r;} }
    public static void main(String[] args){ System.out.println(new Circle(2).area()); }
}
/* Expected Output:
12.566370614359172 (approx)
*/