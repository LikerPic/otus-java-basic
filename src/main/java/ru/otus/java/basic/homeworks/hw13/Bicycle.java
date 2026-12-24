package ru.otus.java.basic.homeworks.hw13;

public class Bicycle extends Transport {
    private int distRest; // запас хода велосипеда [км]

    public Bicycle(String name) {
        super(name, TransportType.BICYCLE);
        distRest = 3000;
    }

    @Override
    public int getDistRest() {
        return distRest;
    }

    @Override
    public boolean move(int distance) {

        if (getDistRest() < distance) return false;
        distRest -= distance;

        return true;
    }
}
