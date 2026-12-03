import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //сканнер, щоб приймати числа від користувача
        Scanner scanner = new Scanner(System.in);
        SelectDifficulty.message(scanner);
        int randomNum = -1;
        while(randomNum == -1) {
            try {
                randomNum = SelectDifficulty.difficult(scanner.nextInt());
            } catch (InputMismatchException e) {
                System.out.println("Введіть ціле число!");
                scanner.nextLine();
            }
        }

        //
        int count = 0;
        boolean rn = false;
        while (!rn) {

            try {
                int number = scanner.nextInt();
                count++;
                if (number > randomNum) {
                    System.out.println("Your number is too big");
                } else if (number < randomNum) {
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
