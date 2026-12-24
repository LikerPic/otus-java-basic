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
    public boolean move(int distance,RoadType roadType) {

        // Может ли транспорт здесь ехать?
        if (!canTravel(roadType)) {
            //comment = tranType + " тут проехать не сможет";
            return false;
        }
        if (getDistRest() < distance) return false;
        distRest -= distance;

        return true;
    }

    @Override
    public boolean canTravel(RoadType roadType) {

        if (roadType == RoadType.FLAT) return true;
        if (roadType == RoadType.FOREST) return true;
        if (roadType == RoadType.MARSH) return false;

        return false;
    }

}
