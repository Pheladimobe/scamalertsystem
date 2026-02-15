
package com.pheladi.scamalert;

public class Scam {

    private String title;
    private String description;
    private String location;

    public Scam(String title, String description, String location) {
        this.title = title;
        this.description = description;
        this.location = location;
    }

    public String getTitle() {
        return title;
    }

    public String getDescription() {
        return description;
    }

    public String getLocation() {
        return location;
    }

    @Override
    public String toString() {
        return "Title: " + title +
                "\nDescription: " + description +
                "\nLocation: " + location +
                "\n------------------------";
    }
}
