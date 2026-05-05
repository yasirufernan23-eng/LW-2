import java.util.Scanner;

public class Q9 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the Investment: ");
        int invest=scanner.nextInt();
        System.out.println("Input the Interest rate(Input with decimaal points): ");
        double rate= scanner.nextDouble();
        System.out.println("Input the no.of years: ");
        int year=scanner.nextInt();

        double out=invest*(Math.pow((1+(rate/100.0)),year));
        System.out.println("Money earned after " +year+ " years: "+out);

    }
}
