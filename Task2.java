// Створити метод, що приймає три числа виводить та повертає найменше
// looking for a min value
// Take turns comparing them and determining which one is the smallest
public class Task2 {
    // Метод для пошуку мінімуму
    public int findMin(int n1, int n2, int n3) {
        int min = n1; // Припускаємо, що n1 найменше
        if (n2 < min) min = n2;
        if (n3 < min) min = n3;
        return min; // Повертаємо результат
    }
}
