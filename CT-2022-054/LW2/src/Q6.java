import javax.xml.crypto.Data;
import java.sql.Date;
import java.time.Year;
import java.util.Scanner;

public class Q6 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Input the Year of Birth: ");
        int year=scanner.nextInt();

        int today= Year.now().getValue();

        int age=today-year;
        System.out.println("You were born in "+year+" and will be (are) "+age+" this year.");
    }
}
