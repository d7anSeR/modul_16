package com.kuspanova.hard.first;

import java.util.ArrayList;
import java.util.List;

public class Subscription {
    private List<Subscriber> subscribers = new ArrayList<>();
    private int currentIssue;

    void addSubs(int id) {
        if (!(subscribers.stream().anyMatch(elem -> elem.getId() == id))){
            subscribers.add(new Subscriber(id));
            System.out.println("Добавлен подписчик с id = " + id);
        } else{
            System.out.println("Подписчик с id = " + id + " уже существует");
        }
    }
    void removeSubs(int id) {
        boolean removed = subscribers.removeIf(elem -> elem.getId() == id);
        if (removed) {
            System.out.println("Удален подписчик с id = " + id);
        } else {
            System.out.println("Подписчика с id = " + id + " не существует");
        }
    }
    void addIssue(int currentIssue) {
        this.currentIssue = currentIssue;
        notifySubscribers();
    }
    void notifySubscribers() {
        System.out.println("Вышел новый выпуск журнала");
        System.out.println("Все подписчики информированы");
        subscribers.forEach(subscriber -> subscriber.setIssue(currentIssue));
        System.out.println(subscribers);
    }
}
