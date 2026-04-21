package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Classwork1 {
    public static void Menu(){
        System.out.println("Меню: ");
        System.out.println("1. Додати елемент в список ");
        System.out.println("2. Видалити елемент з списку ");
        System.out.println("3. Показати вміст списку ");
        System.out.println("4. Перевірити чи є значення в списку");
        System.out.println("5. Замінити значення в списк ");
        System.out.println("0. Вийти ");
    }

    public static void main(String[] args){
        Scanner scanner = new Scanner(System.in);
        List<Integer> list = new ArrayList<>();
        System.out.println("Введіть числа через пробіл:");
        String line = scanner.nextLine();
        String[] parts = line.trim().split("\\s+");
        for (String part : parts) {
            list.add(Integer.parseInt(part));
        }

        int b = 0;
        while(b == 0){
            Menu();
            System.out.println("Виберіть дію для списку:");
            int options = scanner.nextInt();
            if(options == 1){
                System.out.println("Введіть новий елемент у список");
                int new_element = scanner.nextInt();
                list.add(new_element);
            }
            else if (options == 2) {
                System.out.println("Введіть число, яке потрібно видалити:");
                int remove_number = scanner.nextInt();

                if (list.remove(Integer.valueOf(remove_number))) {
                    System.out.println("Елемент видалено.");
                }
                else {
                    System.out.println("Такого елемента немає в списку.");
                }
            }
            else if (options == 3) {
                System.out.println("Вміст списку: " + list);
            }
            else if (options == 4) {
                System.out.println("Введіть число для перевірки:");
                int check_number = scanner.nextInt();

                if (list.contains(check_number)) {
                    System.out.println("Данне значення є в списку.");
                }
                else {
                    System.out.println("Данного значення немає в списку.");
                }
            }
            else if (options == 5) {
                System.out.println("Введіть старе значення:");
                int old_number = scanner.nextInt();

                System.out.println("Введіть нове значення:");
                int new_number = scanner.nextInt();

                int index = list.indexOf(old_number);
                if (index != -1) {
                    list.set(index, new_number);
                    System.out.println("Значення замінено.");
                }
                else {
                    System.out.println("Такого значення немає в списку.");
                }
            }
            else if (options == 0) {
                b = 1;
                System.out.println("Дякую що відвідали нашу програму.");
            }
            else {
                System.out.println("Ви вказали некоректний вибір.");
            }
            scanner.nextLine();
        }
    }
}
