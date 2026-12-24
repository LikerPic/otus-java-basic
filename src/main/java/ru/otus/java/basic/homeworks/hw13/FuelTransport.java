package ru.otus.java.basic.homeworks.hw13;

public class FuelTransport extends Transport {
    private int fuelCur;       // остаток топлива
    private int fuelSpeedLoss; // расход топлива на 1 км пути

    public FuelTransport(String name, TransportType tranType, int fuelCur, int fuelSpeedLoss) {
        super(name, tranType);

        this.fuelCur = fuelCur;
        this.fuelSpeedLoss = fuelSpeedLoss;
    }

    @Override
    public int getDistRest() {
        return fuelCur / fuelSpeedLoss;
    }

    @Override
    public boolean move(int distance) {

        if (getDistRest() < distance) return false;
        fuelCur -= (fuelSpeedLoss * distance);

        return true;
    }
}
