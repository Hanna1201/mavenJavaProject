package org.example;

public abstract class Issue {
    protected String title;
    protected String description;
    protected int priority;
    protected Status status;

    public Issue(String title, String description, int priority, Status status) {
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public Status getStatus() {
        return status;
    }

    public int getPriority() {
        return priority;
    }

    public abstract String getDataForFW();

    public abstract void printInfoTask();
}
