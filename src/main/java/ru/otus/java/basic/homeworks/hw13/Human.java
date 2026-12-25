package ru.otus.java.basic.homeworks.hw13;

public class Human {
    private String name;
    private Transport currentTransport;
    private int staminaCur;       // остаток сил (у.е.)

    public int getStaminaCur() {
        return staminaCur;
    }

    public Human(String name, int staminaCur) {
        this.name = name;
        this.currentTransport = null;
        this.staminaCur = staminaCur;
    }

    public boolean canMoveDist(int staminaSpeedLoss, int distance) {

        return staminaSpeedLoss <= 0 ? true : (staminaCur / staminaSpeedLoss) >= distance;
    }


    /**
     * Метод путешествия человека по дороге типа roadType на расстояние distance на текущем транспорте
     *
     * @param roadType
     * @param distance
     * @return признак успеха
     */
    public boolean travel(RoadType roadType, int distance) {
        boolean suc;
        String comment;
        StringBuilder msg = new StringBuilder("");

        String tranType = currentTransport != null ? currentTransport.getTranType().getTitle() : TransportType.FOOT.getTitle();

        suc = false;
        // Едем
        if (move(distance, roadType, msg)) {
            comment = "Путешествие удалось";
            if (currentTransport != null) {
                comment = "запас хода [" + currentTransport.getDistRest() + " км]";
            }
            suc = true;
        } else {
            comment = "Путешествие не удалось: " + msg;
        }

        Console.printEvent("TRAVEL", tranType + " [" + roadType.getTitle() + " " + distance + " км]", suc, comment, this);

        return suc;
    }

    /**
     * Движение человека на текущем транспорте на расстояние distance по дороге типа roadType
     *
     * @param distance
     * @param roadType
     * @return успешность
     */
    public boolean move(int distance, RoadType roadType, StringBuilder msg) {

        int staminaSpeedLoss;

        msg.setLength(0);
        if (distance <= 0) return false;

        // При движении человека тратятся силы оператора и расходуется ресурс транспорта

        if (currentTransport != null) {
            staminaSpeedLoss = currentTransport.getTranType().getOperatorStaminaSpeedLoss();
            if (!canMoveDist(staminaSpeedLoss, distance)) {msg.append("у человека не хватило сил"); return false;}
            if (!currentTransport.move(distance, roadType, msg)) return false;
        } else {
            staminaSpeedLoss = TransportType.FOOT.getOperatorStaminaSpeedLoss();
            if (!canMoveDist(staminaSpeedLoss, distance)) {msg.append("у человека не хватило сил"); return false;}
        }

        // Расход сил оператора и расход ресурса транспорта должно происходить по принципу всё или ничего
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

        if (this.currentTransport == vehicle) return true;

        if (this.currentTransport != null) {
            if (this.currentTransport != vehicle) {
                comment = "Нельзя пересесть на " + vehicle.getName() + " из-за " + this.currentTransport.getName();
                Console.printEvent("GET_ON", tranType, false, comment, this);

                return false;
            }
        }

        this.currentTransport = vehicle;
        Console.printEvent("GET_ON", tranType, true, "успешно пересел на " + vehicle.getName(), this);

        return true;
    }

    /**
     * Слезть с транспорта
     */
    public void getOutTransport() {

        if (this.currentTransport == null) return;

        String tranType = this.currentTransport.getTranType().getTitle();

        Console.printEvent("GET_OUT", tranType, true, "успешно сошел с " + this.currentTransport.getName(), this);
        this.currentTransport = null;
    }

}
