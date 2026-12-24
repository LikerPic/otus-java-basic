package ru.otus.java.basic.homeworks.hw13;

/**
 * Класс Машина
 */
public class Car extends FuelTransport {

    public Car(String name, int fuelCur) {
        super(name, TransportType.CAR, fuelCur, 1);
    }

    @Override
    public boolean canTravel(RoadType roadType) {

        if (roadType == RoadType.FLAT) return true;
        if (roadType == RoadType.FOREST) return false;
        if (roadType == RoadType.MARSH) return false;

        return false;
    }

}
