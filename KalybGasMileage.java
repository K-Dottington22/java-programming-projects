import java.util.Scanner;

public class GasMileage {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter miles driven: ");
        double miles = scanner.nextDouble();

        System.out.print("Enter gallons of gas used: ");
        double gallons = scanner.nextDouble();

        if (gallons != 0) {
            double mpg = miles / gallons;
            System.out.printf("Miles per gallon (MPG): %.2f\n", mpg);
        } else {
            System.out.println("Gallons cannot be zero.");
        }
    }
}