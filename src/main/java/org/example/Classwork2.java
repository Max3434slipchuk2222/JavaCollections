package org.example;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Classwork2 {
    public static void menu() {
        System.out.println("Меню:");
        System.out.println("1. Додати нового користувача");
        System.out.println("2. Видалення існуючого користувача");
        System.out.println("3. Перевірити чи існує користувач");
        System.out.println("4. Змінити логін існуючого користувача");
        System.out.println("5. Змінити пароль існуючого користувача");
        System.out.println("0. Вихід");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Map<String, String> users = new HashMap<>();

        int a = 0;

        while (a == 0) {
            menu();
            System.out.print("Оберіть дію: ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                System.out.print("Введіть логін: ");
                String login = scanner.nextLine();

                if (users.containsKey(login)) {
                    System.out.println("Такий користувач вже існує.");
                }
                else {
                    System.out.print("Введіть пароль: ");
                    String password = scanner.nextLine();
                    users.put(login, password);
                    System.out.println("Користувача додано.");
                }
            }
            else if (choice == 2) {
                System.out.print("Введіть логін для видалення: ");
                String login = scanner.nextLine();

                if (users.remove(login) != null) {
                    System.out.println("Користувача видалено.");
                }
                else {
                    System.out.println("Користувача не знайдено.");
                }
            }
            else if (choice == 3) {
                System.out.print("Введіть логін для перевірки: ");
                String login = scanner.nextLine();

                if (users.containsKey(login)) {
                    System.out.println("Користувач існує.");
                }
                else {
                    System.out.println("Користувача не існує.");
                }
            }
            else if (choice == 4) {
                System.out.print("Введіть старий логін: ");
                String oldLogin = scanner.nextLine();

                if (users.containsKey(oldLogin)) {
                    System.out.print("Введіть новий логін: ");
                    String newLogin = scanner.nextLine();

                    if (users.containsKey(newLogin)) {
                        System.out.println("Такий новий логін вже існує.");
                    }
                    else {
                        String password = users.get(oldLogin);
                        users.remove(oldLogin);
                        users.put(newLogin, password);
                        System.out.println("Логін змінено.");
                    }
                }
                else {
                    System.out.println("Користувача не знайдено.");
                }
            }
            else if (choice == 5) {
                System.out.print("Введіть логін: ");
                String login = scanner.nextLine();

                if (users.containsKey(login)) {
                    System.out.print("Введіть новий пароль: ");
                    String newPassword = scanner.nextLine();
                    users.put(login, newPassword);
                    System.out.println("Пароль змінено.");
                }
                else {
                    System.out.println("Користувача не знайдено.");
                }
            }
            else if (choice == 0) {
                a +=1;
                System.out.println("Дякую що відвідали нашу програму.");
            }
            else {
                System.out.println("Ви вказали некоректний вибір.");
            }

            System.out.println();
        }
    }
}