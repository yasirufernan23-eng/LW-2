import java.util.Scanner;

public class Q8 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the radius:");
        double radius=scanner.nextDouble();

        final   double PI=3.14;
        double v=((4.0/3.0)*PI*(radius*radius*radius));
        System.out.println("The volume of the Sphere: "+v);

    }
}
