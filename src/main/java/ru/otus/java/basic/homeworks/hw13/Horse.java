package ru.otus.java.basic.homeworks.hw13;

public class Horse extends Transport {
    private int staminaCur;       // остаток сил (у.е.)
    private int staminaSpeedLoss; // расход сил на 1 км пути

    public Horse(String name, int staminaCur) {
        super(name, TransportType.HORSE);

        this.staminaCur = staminaCur;
        this.staminaSpeedLoss = 30;
    }

    @Override
    public int getDistRest() {
        return staminaCur / staminaSpeedLoss;
    }

    @Override
    public boolean move(int distance) {

        if (getDistRest() < distance) return false;
        staminaCur -= (staminaSpeedLoss * distance);

        return true;
    }
}
