import java.util.Scanner;

public class Q5 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the temp.: ");
        int fahrenheit=scanner.nextInt();

        double celsius=(5.0/9.0)*(fahrenheit-32);
        System.out.println("Temp. in Celsius: "+celsius);
    }
}
