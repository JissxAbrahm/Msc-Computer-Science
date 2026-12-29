//A function takes an integer argument and returns the reverse. Another function checks palindrome using the reverse function

class Main {
    static int reverse(int n) {
        int rev = 0;
        while (n > 0) {
            int d = n % 10;
            rev = rev * 10 + d;
            n = n / 10;
        }
        return rev;
    }
    static boolean isPalindrome(int n) {
        if (n == reverse(n))
            return true;
        else
            return false;
    }
    public static void main(String[] args) {
        int num = 121;
        System.out.println("Reverse is: " + reverse(num));
        if (isPalindrome(num))
            System.out.println("The number is a palindrome");
        else
            System.out.println("The number is not a palindrome");
    }
}

OUTPUT:
Reverse is: 121
The number is a palindrome
