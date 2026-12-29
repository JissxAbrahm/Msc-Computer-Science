//Display from n-1 and 1-n using recursive functions

class Main {
    static void printDown(int n) {
        if (n == 0)
            return;
        System.out.print(n + " ");
        printDown(n - 1);
    }
    static void printUp(int n) {
        if (n == 0)
            return;
        printUp(n - 1);
        System.out.print(n + " ");
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.print("From n to 1: ");
        printDown(n);
        System.out.println();
        System.out.print("From 1 to n: ");
        printUp(n);
        System.out.println();
    }
}

OUTPUT:

From n to 1: 5 4 3 2 1 
From 1 to n: 1 2 3 4 5 
