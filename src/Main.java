public class Main {
    public static void main(String[] args) {
        // Повідомлення, про вибір складномті гри
        SelectDifficulty.message();
        // Створюємо випадкове число
        int randomNum = SelectDifficulty.difficult();
        // Сама гра з відгадуванням числа
        SelectDifficulty.gameplay(randomNum);
    }
}
