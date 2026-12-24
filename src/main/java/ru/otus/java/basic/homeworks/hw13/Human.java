package ru.otus.java.basic.homeworks.hw13;

public class Human {
    private String name;
    private TransportType currentTransport;
    private int staminaCur;       // остаток сил (у.е.)

    public int getStaminaCur() {
        return staminaCur;
    }

    public Human(String name, int staminaCur) {
        this.name = name;
        this.currentTransport = TransportType.FOOT;
        this.staminaCur = staminaCur;
    }

    public boolean canMoveDist(int staminaSpeedLoss, int distance) {

        return staminaSpeedLoss <= 0 ? true : (staminaCur / staminaSpeedLoss) >= distance;
    }

    /**
     * Метод путешествия человека по дороге типа roadType на расстояние distance пешком
     *
     * @param roadType
     * @param distance
     * @return признак успеха
     */
    public boolean travel(RoadType roadType, int distance) {
        boolean suc;
        String comment;

        suc = false;
        comment = "";
        do {
            // Проверим, хватает ли сил у оператора
            if (!canMoveDist(TransportType.FOOT.getOperatorStaminaSpeedLoss(), distance)) {
                {
                    comment = "Не хватает сил у Человека";
                    break;
                }
            }

            // Движемся
            if (!move(TransportType.FOOT.getOperatorStaminaSpeedLoss(), distance)) {
                {
                    comment = "Сбой в Матрице...";
                    break;
                }
            }
            //Console.printEvent("MOVE","пешком ["+distance+" км]",true,"успешно прогулялся",this);

            suc = true;
            comment = "Путешествие удалось";
        } while (false);

        Console.printEvent("TRAVEL", "пешком [" + roadType.getTitle() + " " + distance + " км]", suc, comment, this);

        return suc;
    }

    /**
     * Метод путешествия человека по дороге типа roadType на расстояние distance на машине car
     *
     * @param roadType
     * @param distance
     * @param vehicle
     * @return признак успеха
     */
    public boolean travel(RoadType roadType, int distance, Transport vehicle) {
        boolean suc;
        String comment;
        boolean needGetOut = false;
        String tranType = vehicle.getTranType().getTitle();

        suc = false;
        comment = "";
        do {
            // Может ли транспорт здесь ехать?
            if (!vehicle.canTravel(roadType)) {
                comment = tranType + " тут проехать не сможет";
                break;
            }
            needGetOut = true;

            // Садимся на транспорт
            if (!getOnTransport(vehicle)) {
                comment = "Путешествие не удалось";
                break;
            }

            // Проверим, хватает ли запаса хода транспорта
            if (vehicle.getDistRest() < distance) {
                {
                    comment = tranType + " не проедет весь путь";
                    break;
                }
            }
            // Проверим, хватает ли сил у оператора
            if (!canMoveDist(vehicle.getTranType().getOperatorStaminaSpeedLoss(), distance)) {
                {
                    comment = "Не хватает сил у Человека";
                    break;
                }
            }

            // Едем
            if (!vehicle.move(distance) || !move(vehicle.getTranType().getOperatorStaminaSpeedLoss(), distance)) {
                {
                    comment = "Сбой в Матрице...";
                    break;
                }
            }

            //Console.printEvent("MOVE",tranType+" ["+distance+" км]",true,"запас хода ["+vehicle.getDistRest() +" км]",this);

            suc = true;
            comment = "запас хода [" + vehicle.getDistRest() + " км]";
        } while (false);

        Console.printEvent("TRAVEL", tranType + " [" + roadType.getTitle() + " " + distance + " км]", suc, comment, this);

        // Слезаем с транспорта
        if (needGetOut) getOutTransport();

        return suc;
    }

    public boolean move(int staminaSpeedLoss, int distance) {
        if (!canMoveDist(staminaSpeedLoss, distance)) return false;

        staminaCur -= (staminaSpeedLoss * distance);
        return true;
    }

    /**
     * Сесть на транспорт
     *
     * @param vehicle транспорт
     * @return успешность операции
     */
    public boolean getOnTransport(Transport vehicle) {
        String comment;

        String tranType = vehicle.getTranType().getTitle();

        if (this.currentTransport != TransportType.FOOT) {
            if (this.currentTransport != vehicle.getTranType()) {
                comment = "Нельзя пересесть на " + tranType + " из-за " + this.currentTransport.getTitle();
                Console.printEvent("GET_ON", tranType, false, comment, this);

                return false;
            }
        }

        this.currentTransport = vehicle.getTranType();
        Console.printEvent("GET_ON", tranType, true, "успешно пересел на " + tranType, this);

        return true;
    }

    /**
     * Слезть с транспорта
     */
    public void getOutTransport() {

        if (this.currentTransport == TransportType.FOOT) return;

        String tranType = this.currentTransport.getTitle();

        Console.printEvent("GET_OUT", tranType, true, "успешно сошел с " + tranType, this);
        this.currentTransport = TransportType.FOOT;
    }

}
