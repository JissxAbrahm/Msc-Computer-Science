//Create a class for a student having (sno, sname, sprogram). Provide functions for reading and displaying. Also provide a function for comparing two student objects for equality

class Student {
    int sno;
    String sname;
    String sprogram;

    void read(int no, String name, String program) {
        sno = no;
        sname = name;
        sprogram = program;
    }
    void display() {
        System.out.println("SNo: " + sno);
        System.out.println("Name: " + sname);
        System.out.println("Program: " + sprogram);
    }
   boolean isEqual(Student other) {
        if (sno == other.sno && sname.equals(other.sname) && sprogram.equals(other.sprogram))
            return true;
        else
            return false;
    }
}
class Main {
    public static void main(String[] args) {
        Student s1 = new Student();
        Student s2 = new Student();

        s1.read(1, "Sanjay", "MCA");
        s2.read(1, "Sanjay", "MCA");

        System.out.println("Student 1:");
        s1.display();

        System.out.println("\nStudent 2:");
        s2.display();

        if (s1.isEqual(s2))
            System.out.println("\nBoth students are equal");
        else
            System.out.println("\nStudents are different");
    }
}


OUTPUT:

Student 1:
SNo: 1
Name: Sanjay
Program: MCA

Student 2:
SNo: 1
Name: Sanjay
Program: MCA

Both students are equal

