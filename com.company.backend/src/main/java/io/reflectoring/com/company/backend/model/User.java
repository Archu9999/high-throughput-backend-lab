package io.reflectoring.com.company.backend.model;

// i am building a simple rewards app a person has name ans points
//why all this in model means model =data,this file just decsribes whta user is ,not what it does

public class User {
    private final String name;
    private int points;

    public User(String name) { //this is a constructor , this runs when a user is born like a baby name is given and intial value is set
        this.name = name;
        this.points =0;
    }
    public void addPoints(int amount) { // this is a button you can press on the user, like a hey user add some points
        if (amount < 0) {
            throw new IllegalArgumentException("amount must be >= 0");
        }
        this.points += amount;
    }
    public String getName() {
        return name;
    }
    public int getPoints() {
        return points;
    }

}
