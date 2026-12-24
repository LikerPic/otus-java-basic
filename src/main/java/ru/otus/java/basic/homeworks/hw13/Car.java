package ru.otus.java.basic.homeworks.hw13;

/**
 * Класс Машина
 */
public class Car extends FuelTransport {

    public Car(String name, int fuelCur) {
        super(name, TransportType.CAR, fuelCur, 1);
    }
}
