
import java.util.*;

public class Armsstrongnumber {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("enter your number ");
        int n = sc.nextInt();
        System.out.println(isArmstrong_num(n));
    }

    public static boolean isArmstrong_num(int n) {
        int d = countdigits(n);
        int p = n;
        int sum = 0;
        while (n > 0) {
            int rem = n % 10;
            sum = (int) (sum + Math.pow(rem, d));
            n = n / 10;
        }
        if (sum == p) {
            return true;
        } else {
            return false;
        }
    }

    public static int countdigits(int n) {
        if (n == 0) {
            return 1;
        }
        int count = 0;
        while (n > 0) {
            n = n / 10;
            count++;
        }
        return count;

    }
}
