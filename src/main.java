import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        Double Temprature;
        Double newTemprature;
        int choice;

        System.out.println("WELCOME TO TEMPRATURE CALCULATOR BY BRINE");
        System.out.println();

        System.out.println("Type 1: Celcius to Farenhite converter");
        System.out.println("Type 2: Farenhite to Celcius converter");
        System.out.print("Chose an Option : ");
        choice = scanner.nextInt();
        System.out.println();

        if (choice == 1) {
            System.out.println("Celcius to Farenhite Convertion");
            System.out.print("Enter your temprature (Celcius): ");
            Temprature = scanner.nextDouble();
            newTemprature = (Temprature * 9 / 5) + 32;
            System.out.println(Temprature + " (Celcius) = " + newTemprature + " (Farenhite)");
        }

        else if (choice == 2) {
            System.out.println("Farenhite to Celcius Convertion");
            System.out.print("Enter your temprature (Farenhite): ");
            Temprature = scanner.nextDouble();
            newTemprature = (Temprature - 32) * 5 / 9;
            System.out.println(Temprature + " (Farenhite) = " + newTemprature + " (Celcius)");
        }

        else
            System.out.println("Not a valid option try to chose between 1 or 2");

        scanner.close();
    }
}
