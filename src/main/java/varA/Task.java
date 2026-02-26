package varA;

import java.util.Random;
import java.util.Scanner;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Task {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        while (true) {
            System.out.println("ЗАДАНИЕ:");
            System.out.println("1 - Приветствие по имени");
            System.out.println("2 - Аргументы в обратном порядке");
            System.out.println("3 - Случайные числа");
            System.out.println("4 - Проверка пароля");
            System.out.println("5 - Сумма и произведение чисел");
            System.out.println("6 - Информация о разработчике");
            System.out.println("0 - Выход");
            System.out.print("Ваш выбор: ");

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    task1();
                    break;
                case 2:
                    task2();
                    break;
                case 3:
                    task3();
                    break;
                case 4:
                    task4();
                    break;
                case 5:
                    task5();
                    break;
                case 6:
                    task6();
                    break;
                case 0:
                    return;
                default:
                    System.out.println("Неверный выбор!");
            }
        }
    }

    // Задание 1: Приветствие
    public static void task1() {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Введите ваше имя: ");
        String name = scanner.nextLine();
        System.out.println("Привет, " + name + "!");
    }

    // Задание 2: Аргументы в обратном порядке
    public static void task2() {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите несколько слов через пробел:");
        String line = scanner.nextLine();
        String[] words = line.split(" ");

        System.out.println("В обратном порядке:");
        for (int i = words.length - 1; i >= 0; i--) {
            System.out.print(words[i] + " ");
        }
        System.out.println();
    }

    // Задание 3: Случайные числа
    public static void task3() {
        Scanner scanner = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Сколько случайных чисел вывести? ");
        int count = scanner.nextInt();

        System.out.println("С новой строки:");
        for (int i = 0; i < count; i++) {
            System.out.println(random.nextInt(100));
        }

        System.out.println("Через пробел:");
        for (int i = 0; i < count; i++) {
            System.out.print(random.nextInt(100) + " ");
        }
        System.out.println();
    }

    // Задание 4: Проверка пароля
    public static void task4() {
        Scanner scanner = new Scanner(System.in);
        String correctPassword = "123";

        System.out.print("Введите пароль: ");
        String password = scanner.nextLine();

        if (password.equals(correctPassword)) {
            System.out.println("Пароль верный! Доступ разрешен.");
        } else {
            System.out.println("Неверный пароль! Доступ запрещен.");
        }
    }

    // Задание 5: Сумма и произведение
    public static void task5() {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введите числа через пробел:");
        String line = scanner.nextLine();
        String[] numbers = line.split(" ");

        int sum = 0;
        int product = 1;

        for (String num : numbers) {
            int n = Integer.parseInt(num);
            sum += n;
            product *= n;
        }

        System.out.println("Сумма = " + sum);
        System.out.println("Произведение = " + product);
    }

    // Задание 6: Информация о разработчике
    public static void task6() {
        String developer = "Парамонов С.В.";

        LocalDateTime receiveTime = LocalDateTime.now();
        LocalDateTime submitTime = LocalDateTime.now().plusDays(7);

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd.MM.yyyy HH:mm");

        System.out.println("Разработчик: " + developer);
        System.out.println("Дата получения: " + receiveTime.format(formatter));
        System.out.println("Дата сдачи: " + submitTime.format(formatter));
    }
}