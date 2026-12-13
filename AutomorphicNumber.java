import java.math.BigInteger;
import java.util.Scanner;

public class AutomorphicNumber {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        long number = scanner.nextLong();
        if (number < 0) {
            System.out.println("Not Automorphic");
            return;
        }

        BigInteger value = BigInteger.valueOf(number);
        BigInteger divisor = BigInteger.TEN.pow(Long.toString(number).length());
        BigInteger square = value.multiply(value);
        System.out.println(square.mod(divisor).equals(value) ? "Automorphic" : "Not Automorphic");
    }
}
