package ru.otus.java.basic.homeworks.hw13;

public interface InterfaceTransport {

    TransportType getTranType();
    String getName();

    int getDistRest();

    boolean move(int distance, RoadType roadType, StringBuilder msg);
    boolean canTravel(RoadType roadType);
}
