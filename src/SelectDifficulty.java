import java.util.InputMismatchException;
import java.util.Random;

public class SelectDifficulty {
    public static void message(String[] args) {
        System.out.println("Оберіть складність від 1 до 3");
        System.out.println("1 -- випадкове число від 0 до 10;");
        System.out.println("2 -- випадкове число від 0 до 50;");
        System.out.println("3 -- випадкове число від 0 до 100.");
    }

    public static int difficult(int a) {
        Random random = new Random();

        int b;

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

        return b;
    }
}
