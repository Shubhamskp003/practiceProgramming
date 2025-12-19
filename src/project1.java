import java.util.Random;
import java.util.*;
public class project1 {
    static boolean isLeapYear(int year) {

        if (year % 4 == 0) {
            if (year % 100 != 0 || year % 400 == 0) {
                return true;
            }
        }
        return false;
    }
    public boolean isPowerOfTwo(int n) {
        if(n<=0){
            return false;
        }
        return (n&(n-1))==0;
    }


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random rand = new Random();
        System.out.print("Enter number of times to flip the coin: ");
        int n = sc.nextInt();
        if (n <= 0) {
            System.out.println("Please enter a positive integer.");
            return;
        }
        int heads = 0;
        int tails = 0;
        for (int i = 0; i < n; i++) {
            double r = rand.nextDouble(); // 0 to 1
            if (r < 0.5) {
                tails++;
            } else {
                heads++;
            }
        }
        double headPercent = (heads * 100.0) / n;
        double tailPercent = (tails * 100.0) / n;
        System.out.println("Heads: " + heads + " (" + headPercent + "%)");
        System.out.println("Tails: " + tails + " (" + tailPercent + "%)");
    }
}
