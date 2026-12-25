package ru.otus.java.basic.homeworks.hw13;

public abstract class FuelTransport extends Transport {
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
    public boolean move(int distance, RoadType roadType, StringBuilder msg) {

        msg.setLength(0);
        if (distance <= 0) return false;

        // Может ли транспорт здесь ехать?
        if (!canTravel(roadType)) {
            msg.append(getTranType().getTitle() + " тут проехать не сможет");
            return false;
        }

        if (getDistRest() < distance) {
            msg.append("у " + getName() + " не хватает топлива");
            return false;
        }
        fuelCur -= (fuelSpeedLoss * distance);

        return true;
    }
}
