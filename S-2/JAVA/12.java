//Create a class complex having real and imaginary as data members and provide function for read, display, add and multiply

class Complex {
    int real, imag;

    void read(int r, int i) {
        real = r;
        imag = i;
    }

    void display() {
        System.out.println(real + " + " + imag + "i");
    }

    Complex add(Complex other) {
        Complex temp = new Complex();
        temp.real = this.real + other.real;
        temp.imag = this.imag + other.imag;
        return temp;
    }

    Complex multiply(Complex other) {
        Complex temp = new Complex();
        temp.real = this.real * other.real - this.imag * other.imag;
        temp.imag = this.real * other.imag + this.imag * other.real;
        return temp;
    }
}

class Main {
    public static void main(String[] args) {
        Complex c1 = new Complex();
        Complex c2 = new Complex();

        c1.read(3, 2);
        c2.read(1, 4);

        System.out.print("First: ");
        c1.display();

        System.out.print("Second: ");
        c2.display();

        Complex sum = c1.add(c2);
        System.out.print("Sum: ");
        sum.display();

        Complex product = c1.multiply(c2);
        System.out.print("Product: ");
        product.display();
    }
}

OUTPUT:

First: 3 + 2i
Second: 1 + 4i
Sum: 4 + 6i
Product: -5 + 14i
