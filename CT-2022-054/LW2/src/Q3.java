import java.util.Scanner;

public class Q3 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the temperature: ");
        double celsius=scanner.nextDouble();

        double fahrenheit=(1.8*celsius)+32;
        System.out.println("Temperature in Fahrenheit:"+fahrenheit);
    }
}
