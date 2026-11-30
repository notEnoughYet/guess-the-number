import java.util.InputMismatchException;
import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //створюю рандомне число від 0 до 10 включно
        Random random = new Random();
        int fromZeroToTen = random.nextInt(0, 11);

        //сканнер, щоб приймати числа від користувача
        Scanner scanner = new Scanner(System.in);

        //
        int count = 0;
        boolean rn = false;
        while (!rn) {

            try {
                int number = scanner.nextInt();
                count++;
                if (number > fromZeroToTen) {
                    System.out.println("Your number is too big");
                } else if (number < fromZeroToTen) {
                    System.out.println("Your number is too small");
                } else {
                    rn = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Введіть ціле число!");
                scanner.next();
            }



        }

        //
        System.out.println("Congratulations! You win!");
        System.out.println("It took you " + count + " attempts.");
    }
}
