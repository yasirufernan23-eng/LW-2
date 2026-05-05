import java.util.Scanner;

public class Q1 {
    static void main(String[] args) {
        //part1
        int a=2,b=4,c=6,x=8,y=10;

        double output=Math.sqrt(b*b+(4*a*c));
        System.out.println("The square root of B^2 + 4AC (A and C are distinct variables): "+output);

        //part2
        double out=Math.sqrt(x+(4*y*y*y));
        System.out.println("The square root of X + 4Y^3: "+out);

        //part3
        double out3=Math.cbrt(x*y);
        System.out.println("The cube root of the product of X and Y: "+out3);

        //part4
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the radius of the circle: ");
        int radius=scanner.nextInt();

        double out4=(3.154*radius*radius);
        System.out.println("The area of a circle: "+out4);


    }
}
