package ru.otus.java.basic.homeworks.hw13;


/**
 * СПРАВОЧНИК - типы транспорта
 */
public enum TransportType {
    FOOT(   "Пешком",    10),
    CAR(    "Машина",    0),
    HORSE(  "Лошадь",    5),
    BICYCLE("Велосипед", 3),
    JEEP(   "Вездеход",  1);

    private String title;
    private int operatorStaminaSpeedLoss; // расход сил оператора на 1 км пути

    TransportType(String title, int operatorStaminaSpeedLoss) {
        this.title = title;
        this.operatorStaminaSpeedLoss = operatorStaminaSpeedLoss;
    }

    public String getTitle() {
        return title;
    }

    public int getOperatorStaminaSpeedLoss() {
        return operatorStaminaSpeedLoss;
    }
}
