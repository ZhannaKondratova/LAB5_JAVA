// Створити метод,що обчислює та повертає площу паралелограма
// The program takes the length of the base
// and the height of the parallelogram and calculates using the formula
public class Task1 {
    // Головний метод - єдиний на весь проект
    public static void main(String[] args) {
        // Створюємо об'єкти класів (примірники)
        Task1 t1 = new Task1();
        Task2 t2 = new Task2();
        Task3 t3 = new Task3();
        Task4 t4 = new Task4();

        System.out.println("--- Завдання 1 ---");
        double area = t1.calculateParallelogramArea(5.0, 4.0);
        System.out.println("Площа: " + area);

        System.out.println("\n--- Завдання 2 ---");
        int min = t2.findMin(10, 3, 25);
        System.out.println("Найменше: " + min);

        System.out.println("\n--- Завдання 3 ---");
        int[] numbers = {1, 5, 8, 12, 3};
        t3.printArray(numbers);

        System.out.println("\n--- Завдання 4 ---");
        int max = t4.findMax(numbers);
        System.out.println("Найбільше: " + max);
    }

    // Метод першого завдання (не статичний)
    public double calculateParallelogramArea(double a, double h) {
        return a * h; // Повертає площу
    }
}