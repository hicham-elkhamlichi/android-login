package com.example.logapp;

public class Drink {
    private String name;
    private String Description;
    private int imgResource;

    public Drink(String name, String description, int imgResource) {
        this.name = name;
        Description = description;
        this.imgResource = imgResource;
    }

    public static final Drink[] drinks = {
            new Drink("Latte", "A couple of espresso shots with steamed milk", R.drawable.download),
            new Drink("Cappuccino", "Espresso, hot milk, and a steamed milk foam", R.drawable.fsdm),
            new Drink("Filter", "Highest quality beans roasted and brewed fresh", R.drawable.profile)
    };

    public String getName() {
        return name;
    }
    public String getDescription() {
        return Description;
    }
    public int getImgResource() {
        return imgResource;
    }

    @Override
    public String toString() {
        return this.name;
    }
}
