// Створити метод, що повертає найбільше число з масиву (find max)
 // It searches for the largest value in it and returns it for display on the screen
public class Task4 {
    // Метод для пошуку максимуму
    public int findMax(int[] arr) {
        int max = arr[0]; // Починаємо з першого елемента
        for (int i = 1; i < arr.length; i++) {
            if (arr[i] > max) {
                max = arr[i]; // Оновлюємо, якщо знайшли більше
            }
        }
        return max; // Повертаємо максимум
    }
}