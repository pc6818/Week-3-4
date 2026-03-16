import java.util.Scanner;

public class q5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = input.nextInt();
        
        int originalNumber = number;
        int sum = 0;
        
        while (originalNumber != 0) {
            int remainder = originalNumber % 10;
            sum += (remainder * remainder * remainder);
            originalNumber /= 10;
        }
        
        if (sum == number) {
            System.out.println(number + " is an Armstrong number.");
        } else {
            System.out.println(number + " is not an Armstrong number.");
        }
        input.close();
    }
}