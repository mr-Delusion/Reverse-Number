import java.util.Scanner;

public class ReverseNumber {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Enter a 3-digit number: ");
        int number = input.nextInt();

        int reversed = 0;
        int remainder;

        int temp = number;

        // Loop to reverse the number
        while (temp != 0) {
            remainder = temp % 10;        // extract last digit
            reversed = reversed * 10 + remainder; // add it to reversed number
            temp = temp / 10;             // remove last digit
        }

        System.out.println("Reversed Number: " + reversed);
    }
}
