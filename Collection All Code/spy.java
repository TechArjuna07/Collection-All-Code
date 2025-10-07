import java.util.Scanner;

public class spy
 {
    public static void main(String[] args) 
    {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int number = scanner.nextInt();

      
        int sum = 0, product = 1;

       
        int temp = number;
        while (temp > 0) {
            int digit = temp % 10;  
            sum += digit;          
            product *= digit;      
            temp /= 10;             
        }

       
        if (sum == product) {
            System.out.println(number + " is a Spy number.");
        } else {
            System.out.println(number + " is not a Spy number.");
        }

        scanner.close();
    }
}