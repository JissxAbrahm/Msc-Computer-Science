//15-Puzzle (Experiential Learning)

import java.util.Scanner;

class Main {
    public static void main(String[] args) {
        int[][] board = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12},
            {13, 14, 15, 0}
        };
        Scanner sc = new Scanner(System.in);
        System.out.println("15 Puzzle Board:");
        for (int i = 0; i < 4; i++) {
            for (int j = 0; j < 4; j++) {
                if (board[i][j] == 0)
                    System.out.print("   ");
                else
                    System.out.print(board[i][j] + "  ");
            }
            System.out.println();
        }
    }
}

OUTPUT:

15 Puzzle Board:
1  2  3  4  
5  6  7  8  
9  10  11  12  
13  14  15     
