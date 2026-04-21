package org.example;

public class Client {
    String name;
    int priority;

    public Client(String name, int priority) {
        this.name = name;
        this.priority = priority;
    }

    @Override
    public String toString() {
        return "Клієнт: ім'я = " + name + ", приорітет =" + priority;
    }
}
