//Create a class for CString having a string data member and provide functions for read, display, compare (return Boolean value), add and concatenate

class CString {
    String str;
    void read(String s) {
        str = s;
    }
    void display() {
        System.out.println(str);
    }
    boolean compare(CString other) {
        return str.equals(other.str);
    }
    CString concatenate(CString other) {
        CString temp = new CString();
        temp.str = this.str + other.str;
        return temp;
    }
}
class Main {
    public static void main(String[] args) {
        CString s1 = new CString();
        CString s2 = new CString();

        s1.read("Hello");
        s2.read("World");

        System.out.print("s1: ");
        s1.display();

        System.out.print("s2: ");
        s2.display();

        System.out.println("Are equal? " + s1.compare(s2));

        CString s3 = s1.concatenate(s2);
        System.out.print("After concatenate: ");
        s3.display();
    }
}

OUTPUT:

s1: Hello
s2: World
Are equal? false
After concatenate: HelloWorld
