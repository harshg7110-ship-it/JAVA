import java.util.Scanner;
public class multiple_input {
   public static void main(String[] args){
    Scanner sc =new Scanner(System.in);

    System.out.print("Enter Student Name: ");
    String name = sc.nextLine();
    
    System.out.print("Enter Roll Number: ");
    int rollNumber = sc.nextInt();
    
    System.out.println("Name:" + name );
    System.out.println("Roll Number: " + rollNumber);
    
}
}