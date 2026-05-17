// Створити метод, що виводить масив
// Loops through each element and beautifully prints them to the terminal on a single line.
public class Task3 {
    // Метод для виведення масиву (void - нічого не повертає)
    public void printArray(int[] arr) {
        System.out.print("Елементи масиву: ");
        for (int x : arr) {
            System.out.print(x + " "); // Друк в рядок
        }
        System.out.println(); // Перехід на новий рядок
    }
}