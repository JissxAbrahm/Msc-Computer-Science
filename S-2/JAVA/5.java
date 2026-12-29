// Implement a Java program to pass an array in different ways

class Main {
    static void show1(int[] a) {
        for (int i = 0; i < a.length; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    static void show2(int[] a, int n) {
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 40, 50};

        System.out.println("Passing whole array:");
        show1(arr);

        System.out.println("Passing array with size:");
        show2(arr, 5);
    }
}

Passing whole array:
10 20 30 40 50 
Passing array with size:
10 20 30 40 50 
