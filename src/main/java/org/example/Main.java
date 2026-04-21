package org.example;

import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void MyArrayList()
    {
        List<String> items = new ArrayList<String>();
        items.add("Яблука");
        items.add("Черешні");
        items.add("Вишні");

        System.out.println("Список фруктів");
        for (var item : items)
            System.out.println(item);

        System.out.println("item 0: "+ items.get(0));

        items.set(1, "Зефір");
        System.out.println("Список фруктів зміна елемента");
        for (var item : items)
            System.out.println(item);
        items.remove(0);
//        items.remove("Зефір");
        System.out.println("Усі козаки: " + items);
    }

    public static void SortArrayList() {
        List<Integer> numbers =
                new ArrayList<>(Arrays.asList(2,6,8,12,5,2,0));
        //Collections.sort(numbers);
        //System.out.println("Сортований  писок "+ numbers);
        numbers.sort(null);
        System.out.println("Сортований  cписок "+ numbers);

//        numbers.sort((a,b) -> b-a);
        Collections.sort(numbers,Collections.reverseOrder());
        System.out.println("Зворотрній порядок  "+ numbers);

    }

    public static void ArrayRemoveItem() {
        List<String> colors = new ArrayList<>(
                Arrays.asList("Зелений","Червоний","Жовтий","Синій","Баклажаний")
        );
//        for (var item : colors) {
//            if(item.equals("Жовтий"))
//                colors.remove(item);
//        }
        Iterator<String> iter = colors.iterator();
        while(iter.hasNext()) {
            if(iter.next().equals("Зелений"))
                iter.remove();
        }
        System.out.println("Список кольорів: "+ colors);

        colors = new ArrayList<>(
                Arrays.asList("Зелений","Жовтий","Червоний","Жовтий","Синій","Баклажаний")
        );
        colors.removeAll(Arrays.asList("Жовтий"));
        System.out.println("Remove All "+ colors);

        colors = new ArrayList<>(
                Arrays.asList("Зелений","Жовтий","Банановий","Червоний",
                        "Жовтий","Синій","Баклажаний")
        );
        colors = colors.stream()
                .filter(c->!c.equals("Банановий"))
                .collect(Collectors.toList());
        System.out.println("Remove stream "+ colors);
    }

    //Dictionary - у C#
    public static void MyHashMap() {
        Map<String, Integer> map = new HashMap<>();
        map.put("Іван", 24);
        map.put("Петро", 19);
        map.put("Панас", 12);
        map.put("Панас", 18);
        System.out.println("HashMap "+ map);

        System.out.println("Іван його вік "+map.get("Іван"));
    }

    public static void main(String[] args) {
        //MyArrayList();
       // SortArrayList();
       // ArrayRemoveItem();
        //MyHashMap();
        //     List<Person> people = Arrays.asList(
        //        new Person("Семен", 12),
       //         new Person("Максим", 16),
        //        new Person("Степан", 3)
       // );
       // Collections.sort(people);
        //System.out.println("Сортований список " + people);

       // Collections.sort(people, Comparator.comparing(Person::getName));
        //System.out.println("Сортування по імені " + people);

        //Collections.sort(people, Comparator.comparing(Person::getAge).reversed());
       // System.out.println("Сортування по вікові(спадання) " + people);
    }
}