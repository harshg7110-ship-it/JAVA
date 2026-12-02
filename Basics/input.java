import java.util.Scanner; // Import Scanner class to take input from the user
public class input {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in); // Creating Scanner object to take input from the keyboard
        System.out.print("Give input: "); // Asking the user to enter a number
        int n = sc.nextInt(); // Taking an integer input and storing it in variable n
        System.out.println("n = " + n); // Printing the value of n
        sc.close(); // Closing the Scanner object
    }
}