
class NestedPrime
 {

    public static void main(String args[]) {

        int s, e = 50, f, n, i;
        for (s = 10; s <= e; s++) {
            f = 0;

            n = s;
            i = 2;
            while (i < n) {
                if (n % i == 0) {
                    f = 1;
                    break;
                }
                i++;
            }
            if (f == 0) {
                System.out.println(n + "is prime");
            }
        }
    }
}
