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
    public boolean move(int distance, RoadType roadType, StringBuilder msg) {

        msg.setLength(0);
        if (distance <= 0) return false;

        // Может ли транспорт здесь ехать?
        if (!canTravel(roadType)) {
            msg.append(getTranType().getTitle() + " тут проехать не сможет");
            return false;
        }
        if (getDistRest() < distance) {
            msg.append(getTranType().getTitle() + " не хватает сил");
            return false;
        }
        staminaCur -= (staminaSpeedLoss * distance);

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
