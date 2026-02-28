import java.util.*;

class PaliDrome2 {
    public static void main(String args[]) {
        Scanner IN = new Scanner(System.in);
        int r, rn = 0, c, n;
        System.out.println("Enter the any Number");
        n = IN.nextInt();
        c = n;
        for (; n != 0;) {
            r = n % 10;
            rn = rn * 10 + r;
            n = n / 10;
        }
        if (c == rn) {
            System.out.println("Numner is the pallidrome");
        } else {
            System.out.println("Number is not pallidrome");
        }
        IN.close();
    }
}