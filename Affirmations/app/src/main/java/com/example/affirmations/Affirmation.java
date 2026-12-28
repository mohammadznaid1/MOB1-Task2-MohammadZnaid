package com.example.affirmations;

public class Affirmation {

    private final int imageResourceId;
    private final int stringResourceId;

    public Affirmation(int imageResourceId, int stringResourceId) {
        this.imageResourceId = imageResourceId;
        this.stringResourceId = stringResourceId;
    }

    public int getImageResourceId() {
        return imageResourceId;
    }

    public int getStringResourceId() {
        return stringResourceId;
    }
}