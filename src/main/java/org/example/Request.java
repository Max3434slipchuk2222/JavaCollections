package org.example;

import java.time.LocalDateTime;

public class Request {
    String user;
    LocalDateTime time;

    public Request(String user, LocalDateTime time) {
        this.user = user;
        this.time = time;
    }

    @Override
    public String toString() {
        return "Інформація про запит: Клієнт = " + user + ", час відправки =" + time;
    }
}
