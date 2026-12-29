//A function takes two integer arguments and returns the maximum. Use this function to find the maximum of three numbers

class Main {
    static int max(int a, int b) {
        if (a > b)
            return a;
        else
            return b;
    }
    public static void main(String[] args) {
        int x = 12;
        int y = 45;
        int z = 28;
        int result = max(max(x, y), z);
        System.out.println("Maximum of three numbers is: " + result);
    }
}

OUTPUT:

Maximum of three numbers is: 45
