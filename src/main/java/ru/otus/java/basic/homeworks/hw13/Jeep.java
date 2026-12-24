package ru.otus.java.basic.homeworks.hw13;

/**
 * Класс Вездеход
 */
public class Jeep extends FuelTransport {

    public Jeep(String name) {
        super(name, TransportType.JEEP, 1000, 10);
    }

    @Override
    public boolean canTravel(RoadType roadType) {

        if (roadType == RoadType.FLAT) return true;
        if (roadType == RoadType.FOREST) return true;
        if (roadType == RoadType.MARSH) return true;

        return false;
    }
}
