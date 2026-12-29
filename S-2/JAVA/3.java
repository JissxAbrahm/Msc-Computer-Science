//Keep a secret number between 20 and 30 in your program. 
Ask the user to predict a number between 20 and 30. Use a do-while loop until the user predicts your secret number and displays the count of attempts. [Experiential Learning]

import java.util.Scanner;
class Main {
    public static void main(String[] args) {
        int secret = 25;          // secret number between 20 and 30
        Scanner sc = new Scanner(System.in);
        int guess;
        int count = 0;

        do {
            System.out.print("Guess a number between 20 and 30: ");
            guess = sc.nextInt();
            count = count + 1;
        } while (guess != secret);

        System.out.println("Correct! You guessed the secret number.");
        System.out.println("Number of attempts: " + count);
    }
}

OUTPUT:

Guess a number between 20 and 30: 22
Guess a number between 20 and 30: 28
Guess a number between 20 and 30: 25
Correct! You guessed the secret number.
Number of attempts: 3
