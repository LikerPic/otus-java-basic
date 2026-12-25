package ru.otus.java.basic.homeworks.hw13;

public abstract class Transport implements InterfaceTransport {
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

    public abstract boolean move(int distance, RoadType roadType, StringBuilder msg);


    /**
     * Может ли транспорт передвигаться по дороге roadType?
     *
     * @param roadType тип дороги
     * @return да/нет
     */
    public abstract boolean canTravel(RoadType roadType);

}
