import java.util.Scanner;

public class Q7 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the Height(includ decimal points as well): ");
        double height=scanner.nextDouble();
        System.out.println("Input the wight: ");
        int weight=scanner.nextInt();

        double bmi=(weight/((height/100.0)*(height/100.0)));
        System.out.println("BMI is: "+bmi);
    }
}
