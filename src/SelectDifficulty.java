import java.util.InputMismatchException;
import java.util.Random;

public class SelectDifficulty {
    public static void message() {
        System.out.println("Оберіть складність від 1 до 3");
        System.out.println("1 -- випадкове число від 0 до 10;");
        System.out.println("2 -- випадкове число від 0 до 50;");
        System.out.println("3 -- випадкове число від 0 до 100.");
    }

    public static int difficult() {
        Random random = new Random();

        int b = 0;
        boolean flag = false;
        while (!flag) {
            try {
                int a = Input.SCANNER.nextInt();
                switch (a) {
                    case 1:
                        b = random.nextInt(11); //створюю рандомне число від 0 до 10 включно
                        System.out.println("Рівень складності: Легкий. Спробуйте вгадати число від 0 до 10");
                        break;
                    case 2:
                        b = random.nextInt(51);
                        System.out.println("Рівень складності: Середній. Спробуйте вгадати число від 0 до 50");
                        break;
                    case 3:
                        b = random.nextInt(101); //створюю рандомне число від 0 до 100 включно
                        System.out.println("Рівень складності: Складний. Спробуйте вгадати число від 0 до 100");
                        break;
                    default:
                        b = random.nextInt(11);
                        System.out.println("Рівень складності: Легкий. Спробуйте вгадати число від 0 до 10");
                        break;
                }
                flag = true;
            } catch (InputMismatchException e) {
                System.out.println("Введіть ціле число!");
                Input.SCANNER.nextLine();
            }
        }

        return b;
    }

    public static void gameplay(int randomNum) {
        // Створюємо лічильник кількості спроб
        int count = 0;
        boolean flag = false;
        while (!flag) {

            try {
                int number = Input.SCANNER.nextInt();
                count++;
                if (number > randomNum) {
                    System.out.println("Your number is too big");
                } else if (number < randomNum) {
                    System.out.println("Your number is too small");
                } else {
                    flag = true;
                }
            } catch (InputMismatchException e) {
                System.out.println("Введіть ціле число!");
                Input.SCANNER.next();
            }


        }

        //
        System.out.println("Congratulations! You win!");
        System.out.println("It took you " + count + " attempts.");
    }

    public static boolean wantToPlay() {
        boolean flag;
        System.out.println("Do you want to play again?");
        System.out.println("1. YES");
        System.out.println("2. NO");
        int num = Input.SCANNER.nextInt();
        switch (num) {
            case 1:
                flag = true;
                break;
            default:
                flag = false;
                break;
        }
        return flag;
    }
}

