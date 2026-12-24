package ru.otus.java.basic.homeworks.hw13;

public abstract class Transport {
    private String name;            // наименование транспорта
    private TransportType tranType; // тип транспорта

    public TransportType getTranType() {
        return tranType;
    }

    public String getName() {
        return name;
    }

    public Transport(String name, TransportType tranType) {
        this.name = name;
        this.tranType = tranType;
    }

    public abstract int getDistRest();

    public abstract boolean move(int distance);


    /**
     * Может ли транспорт передвигаться по дороге roadType?
     *
     * @param roadType тип дороги
     * @return да/нет
     */
    public boolean canTravel(RoadType roadType) {

        if (tranType == TransportType.CAR) {
            if (roadType == RoadType.FLAT) return true;
            if (roadType == RoadType.FOREST) return false;
            if (roadType == RoadType.MARSH) return false;
        }

        if (tranType == TransportType.BICYCLE) {
            if (roadType == RoadType.FLAT) return true;
            if (roadType == RoadType.FOREST) return true;
            if (roadType == RoadType.MARSH) return false;
        }

        if (tranType == TransportType.JEEP) {
            if (roadType == RoadType.FLAT) return true;
            if (roadType == RoadType.FOREST) return true;
            if (roadType == RoadType.MARSH) return true;
        }

        if (tranType == TransportType.HORSE) {
            if (roadType == RoadType.FLAT) return true;
            if (roadType == RoadType.FOREST) return true;
            if (roadType == RoadType.MARSH) return false;
        }

        return false;
    }


}
