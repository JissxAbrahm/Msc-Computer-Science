//4. Implement searching and sorting elements in an Array

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[5];

        System.out.println("Enter 5 numbers:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        
        for (int i = 0; i < 5; i++) {
            for (int j = 0; j < 4; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
        System.out.println("Sorted array:");
        for (int i = 0; i < 5; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
        
      System.out.print("Enter number to search: ");
        int key = sc.nextInt();
        for (int i = 0; i < 5; i++) {
            if (arr[i] == key) {
                System.out.println("Found at position " + (i + 1));
                return;
            }
        }
        System.out.println("Not found");
    }
}

OUTPUT:

Enter 5 numbers:
45
12
78
3
29
Sorted array:
3 12 29 45 78 
Enter number to search: 29
Found at position 3
