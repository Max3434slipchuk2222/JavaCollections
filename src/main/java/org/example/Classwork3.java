package org.example;

import java.time.LocalDateTime;
import java.util.LinkedList;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Scanner;

public class Classwork3 {

    public static void menu() {
        System.out.println("Меню:");
        System.out.println("1. Додати клієнта в чергу");
        System.out.println("2. Обробити наступний запит");
        System.out.println("3. Показати чергу запитів");
        System.out.println("4. Показати статистику");
        System.out.println("0. Вихід");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        PriorityQueue<Client> requestQueue = new PriorityQueue<>(
                (a, b) -> Integer.compare(b.priority, a.priority)
        );

        Queue<Request> newQueue = new LinkedList<>();

        int a = 0;

        while (a == 0) {
            menu();
            System.out.print("Оберіть дію: ");
            int choice = Integer.parseInt(scanner.nextLine());

            if (choice == 1) {
                System.out.print("Введіть ім'я клієнта: ");
                String name = scanner.nextLine();

                System.out.print("Введіть пріоритет: ");
                int priority = Integer.parseInt(scanner.nextLine());

                requestQueue.add(new Client(name, priority));
                System.out.println("Клієнта додано до черги.");

            } else if (choice == 2) {
                if (requestQueue.isEmpty()) {
                    System.out.println("Черга порожня.");
                }
                else {
                    Client client = requestQueue.poll();
                    System.out.println("Обробляється запит клієнта: " + client.name);

                    newQueue.add(new Request(client.name, LocalDateTime.now()));
                }

            } else if (choice == 3) {
                if (requestQueue.isEmpty()) {
                    System.out.println("Черга порожня.");
                }
                else {
                    System.out.println("Черга запитів:");
                    for (Client client : requestQueue) {
                        System.out.println(client);
                    }
                }

            } else if (choice == 4) {
                if (newQueue.isEmpty()) {
                    System.out.println("Статистика порожня.");
                }
                else {
                    System.out.println("Статистика запитів:");
                    for (Request info : newQueue) {
                        System.out.println(info);
                    }
                }

            } else if (choice == 0) {
                System.out.println("Дякую що відвідали нашу програму.");
                a+=1;

            }
            else {
                System.out.println("Ви ввели некоректний вибір.");
            }

            System.out.println();
        }
    }
}