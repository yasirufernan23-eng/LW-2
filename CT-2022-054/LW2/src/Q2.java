import java.util.Scanner;

public class Q2 {
    static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Input the length: ");
        double cent = scanner.nextDouble();

        double inches = cent / 2.54;
        int feet = (int)inches /12;
        double inch = inches % 12;

        System.out.println("Input in,");
        System.out.println("Feet:" + feet);
        System.out.println("Inches:"+inch);
    }
}
