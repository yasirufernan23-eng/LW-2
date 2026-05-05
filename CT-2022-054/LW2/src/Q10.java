import java.util.Scanner;

public class Q10 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the loan amount:");
        int loan=scanner.nextInt();
        System.out.println("Input the interest rate(Include the decimal points as well):");
        double rate=scanner.nextDouble();
        System.out.println("Input the loan period:");
        int year=scanner.nextInt();

        double monthlyrate=rate/100.0/12;
        int payments=year*12;
        double monthlypayment=(loan*monthlyrate)/(1-Math.pow(1/(1+monthlyrate),payments));
        double totalpayment=monthlypayment*payments;

        System.out.println("Monthly Rate: "+monthlyrate);
        System.out.println("No.of Payments:"+payments);
        System.out.println("Monthly Payment:"+monthlypayment);
        System.out.println("Total Payment: "+totalpayment);
    }
}
