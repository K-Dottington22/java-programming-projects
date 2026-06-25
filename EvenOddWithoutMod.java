
// Exercise 2: Check if number is even or odd without using % operator
import java.util.Scanner;

public class EvenOddWithoutMod {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter an integer: ");
        int number = scanner.nextInt();

        if ((number / 2) * 2 == number) {
            System.out.println(number + " is even.");
        } else {
            System.out.println(number + " is odd.");
        }
    }
}
