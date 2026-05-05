import java.util.Scanner;

public class Q4 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the weight: ");
        double weight=scanner.nextDouble();

        double calories=weight*19;
        System.out.println("The calorie count: "+calories);
    }
}
