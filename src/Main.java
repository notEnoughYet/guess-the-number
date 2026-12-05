public class Main {
    public static void main(String[] args) {
        // Повідомлення, про вибір складноcті гри
        boolean flag = true;
        while (flag) {
            SelectDifficulty.message();
            // Створюємо випадкове число
            int randomNum = SelectDifficulty.difficult();
            // Сама гра з відгадуванням числа
            SelectDifficulty.gameplay(randomNum);
            if (!SelectDifficulty.wantToPlay()) {
                break;
            }
        }
    }
}
