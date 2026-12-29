//Create a program for adding, subtracting, multiplying and dividing two numbers using object-oriented concepts

class Calculator {
    int a, b;
    void set(int x, int y) {
        a = x;
        b = y;
    }
    void add() {
        System.out.println("Addition: " + (a + b));
    }
    void sub() {
        System.out.println("Subtraction: " + (a - b));
    }
    void mul() {
        System.out.println("Multiplication: " + (a * b));
    }
    void div() {
        System.out.println("Division: " + (a / b));
    }
}
class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        c.set(20, 5);

        c.add();
        c.sub();
        c.mul();
        c.div();
    }
}

OUTPUT:

Addition: 25
Subtraction: 15
Multiplication: 100
Division: 4
