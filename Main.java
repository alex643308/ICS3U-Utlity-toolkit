//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;
import java.util.Arrays;
import java.util.Random;
public class Main {
    public static double areaofacircle(double radius) {
        return Math.PI * radius * radius;
    }

    public static int[] buildarray(Scanner scanner) {
        System.out.println("how many numbers would you like?");
        int limit = scanner.nextInt();
        int[] nums = new int[limit];
        for (int i = 0; i < limit; i++) {
            System.out.println("please input " + i + ":");
            nums[i] = scanner.nextInt();
        }
        return nums;
    }

    public static int findthesmallest(int[] arr) {
        int smallest = arr[0];
        for (int n : arr) {
            if (n < smallest) smallest = n;
        }

        return smallest;
    }

    public static int findthebiggest(int[] arr) {
        int biggest = arr[0];
        for (int n : arr) {
            if (n > biggest) biggest = n;
        }

        return biggest;
    }

    public static String passwordrandomizer(int length) {
        String characters = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmopqrstuvwxyz1234567890";
        Random random = new Random();
        StringBuilder pwsd = new StringBuilder();
        for (int i = 0; i < length; i++) {
            pwsd.append(characters.charAt(random.nextInt(characters.length())));
        }
        return pwsd.toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do {
            System.out.println("welcome to utility toolkit! What do you wanna calculate today? ");
            System.out.println("1.Area of a circle ");
            System.out.println("2.find the smallest number in array ");
            System.out.println("3.find the biggest number in array ");
            System.out.println("4.generate random password ");
            System.out.println("5. exit ");
            choice = scanner.nextInt();
            if (choice == 1) {
                System.out.println("please input the radius:");
                double radius = scanner.nextDouble();
                System.out.println("area of the circle is " + areaofacircle(radius));
            } else if (choice == 2) {
                int[] arrsmall = buildarray(scanner);
                System.out.println("smallest number is: " + findthesmallest(arrsmall));
            } else if (choice == 3) {
                int[] arrlarge = buildarray(scanner);
                System.out.println("the largest number is: " + findthebiggest(arrlarge));
            } else if (choice == 4) {
                int length = scanner.nextInt();
                System.out.println("ur random password is: " + passwordrandomizer(length));
            } else if (choice == 5) {
                System.out.println("goodbye cya next time");
            } else {
                System.out.println("invaild choice, please try again.");
                scanner.close();
            }
        } while(choice != 5);
    }
}
