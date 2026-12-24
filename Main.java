import java.io.IOException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scanner = new Scanner(System.in);
        int count = 0;

        while (count < 3) {
            System.out.print("Введите имя программы №" + (count + 1) + ": ");
            String name = scanner.nextLine().trim();

            try {
                Process process = new ProcessBuilder(name).start();
                // Считаем только успешные запуски
                count++;

                System.out.println("Имя программы: " + name);
                System.out.println("PID: " + process.pid());
                System.out.println("Процесс работает: " + process.isAlive());

                System.out.print("Завершить процесс? (д/н): ");
                String answer = scanner.nextLine().trim();
                if (answer.equalsIgnoreCase("д") || answer.equalsIgnoreCase("да")) {
                    process.destroy();
                    // Ждём, пока программа закроется
                    process.waitFor();
                    System.out.println("Процесс завершён.");
                }
            } catch (IOException e) {
                System.out.println("Не удалось запустить программу. Проверьте имя.");
            }
        }
    }
}
