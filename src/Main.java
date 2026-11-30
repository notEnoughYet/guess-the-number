import java.util.Random;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        //створюю рандомне числе від 0 до 10 включно
        Random random = new Random();
        int fromZeroToTen = random.nextInt(0, 11);

        //сканнер, щоб приймати числа від користувача
        Scanner scanner = new Scanner(System.in);

        //
        int count = 0;
        boolean rn = false;
        while (!rn) {
            int number = scanner.nextInt();
            count++;
            if (number > fromZeroToTen) {
                System.out.println("Your number is too big");
            } else if (number < fromZeroToTen) {
                System.out.println("Your number is too small");
            } else {
                rn = true;
            }
        }

        //
        System.out.println("Congratulations! You win!");
        System.out.println("It took you " + count + " attempts.");
    }
}
