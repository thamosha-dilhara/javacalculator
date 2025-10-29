import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double principal;
        double rate;
        int timesCompound;
        int years;
        double amount;

        System.out.print("Enter the principal amount: ");
        principal = scanner.nextDouble();

        System.out.print("Enter the interest rate(in %): ");
        rate=scanner.nextDouble()/200;

        System.out.print("Enter the times of compound years: ");
        timesCompound = scanner.nextInt();

        System.out.print("Enter the years: ");
        years = scanner.nextInt();

        amount = principal* Math.pow(1+rate, years * timesCompound);

        System.out.printf("Your amount after %d years is:%.2f", years, amount);

        scanner.close();
        }
    }
