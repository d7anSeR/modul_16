package com.kuspanova.hard.first;

public class Subscriber {
    private int id;
    private int currentIssue;

    Subscriber(int id) {
        this.id = id;
    }

    int getId() {
        return id;
    }

    void setIssue(int currentIssue) {
        this.currentIssue = currentIssue;
    }

    @Override
    public String toString() {
        return "Subscriber{" +
                "id=" + id +
                ", currentIssue=" + currentIssue +
                '}';
    }
}
