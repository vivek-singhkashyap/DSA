package Function;

public class Conversion {

    public static void binToDec(int x) {
        int power = 0;
        int dec = 0;

        while (x > 0) {
            int lastDigit = x % 10;
            x /= 10;
            dec = (int) (dec + (lastDigit * Math.pow(2, power)));
            power += 1;
        }
        System.out.println(dec);
    }

    public static void decToBin(int x) {
        int bn= 0;
        int pow = 0;
        while (x > 0) {
             int rem = x % 2;
            x /= 2;
            bn = bn + (int)(rem * Math.pow(10, pow));
            pow += 1;

        }
        System.out.println(bn);
    }

    public static void main(String[] args) {

        decToBin(5);

    }
}
