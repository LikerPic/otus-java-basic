package ru.otus.java.basic.homeworks.hw11;

public abstract class Animal {
    private String animalType;        // тип животного
    private String name;              // имя
    private int speedRun;             // скорость бега м/с
    private int speedSwim;            // скорость плавания м/с
    private int staminaTot;           // выносливость общая (у.е.)
    private int staminaCur;           // остаток выносливости (у.е.)
    private int staminaSpeedLossRun;  // расход выносливости на 1 м бега
    private int staminaSpeedLossSwim; // расход выносливости на 1 м плавания

    public Animal(String animalType, String name, int speedRun, int speedSwim, int stamina, int staminaSpeedLossSwim) {
        this.animalType = animalType;
        this.name = name;
        this.speedRun = speedRun;
        this.speedSwim = speedSwim;
        this.staminaTot = stamina;
        this.staminaCur = stamina;
        this.staminaSpeedLossRun = 1; // по условиям задачи для всех животных
        this.staminaSpeedLossSwim = staminaSpeedLossSwim;
    }

    // бег на дистанцию distance (м)
    // возвращает длительность бега (с)
    public int run(int distance) {
        int dur = 0;
        int staminaToLoss;
        int distToGo = 0;
        int res;

        do {
            if (speedRun == 0 || staminaSpeedLossRun == 0) break; // животное не умеет бегать

            distToGo = Math.min(distance, getDistRunRest()); // фактически пройденная дистанция исходя из остатка сил животного
            staminaToLoss = distToGo * staminaSpeedLossRun;
            staminaCur -= staminaToLoss;

            dur = distToGo / speedRun;
        } while (false);

        res = (distToGo < distance) ? -1 : dur; // по условию задачи надо вернуть -1 если сил не хватило на всю дистанцию
        info("RUN", String.format("%d м", distance), String.format("%d c%s", dur, (distToGo < distance) ? "[устал!]" : ""));

        return res;
    }

    // плавание на дистанцию distance (м)
    // возвращает длительность плавания (с)
    public int swim(int distance) {
        int dur = 0;
        int staminaToLoss;
        int distToGo = 0;
        int res;

        do {
            if (speedSwim == 0 || staminaSpeedLossSwim == 0) break;  // животное не умеет плавать

            distToGo = Math.min(distance, getDistSwimRest()); // фактически пройденная дистанция исходя из остатка сил животного
            staminaToLoss = distToGo * staminaSpeedLossSwim;
            staminaCur -= staminaToLoss;

            dur = distToGo / speedSwim;
        }
        while (false);

        res = (distToGo < distance) ? -1 : dur; // по условию задачи надо вернуть -1 если сил не хватило на всю дистанцию
        info("SWIM", String.format("%d м", distance), String.format("%d c%s", dur, (distToGo < distance) ? "[устал!]" : ""));

        return res;
    }

    // выводит статус животного
    public void info() {
        String distRunRest = Integer.toString(getDistRunRest());
        String distSwimRest = Integer.toString(getDistSwimRest());
        Animal.printAction("INFO", "Скорость", String.format("%d/%d м/с", speedRun, speedSwim));
        Animal.printAnimal(animalType, name, Integer.toString(staminaCur), distRunRest, distSwimRest);
    }

    public void info(String action, String par, String actionRes) {
        String distRunRest = Integer.toString(getDistRunRest());
        String distSwimRest = Integer.toString(getDistSwimRest());
        Animal.printAction(action, par, actionRes);
        Animal.printAnimal(animalType, name, Integer.toString(staminaCur), distRunRest, distSwimRest);
    }


    private int getDistSwimRest() {
        return staminaSpeedLossSwim <= 0 ? 0 : (int) (staminaCur / staminaSpeedLossSwim);
    }

    private int getDistRunRest() {
        return staminaSpeedLossRun <= 0 ? 0 : (int) (staminaCur / staminaSpeedLossRun);
    }

    public static void infoStart() {
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
        printAction("Событие", "Параметр", "Значение");
        printAnimal("Тип", "Кличка", "Выносливость", "Запас хода, м", "Запас брода, м");
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
    }

    public static void printAction(String action, String par, String res) {
        System.out.printf("| %10s| %9s| %12s| ", action, par, res);
    }

    public static void printAnimal(String animalType, String name, String staminaCur, String distRunRest, String distSwimRest) {
        System.out.printf("%13s| %13s| %12s| %13s| %14s|\n", animalType, name, staminaCur, distRunRest, distSwimRest);
    }

    public static void infoEnd() {
        System.out.println("-----------------------------------------------------------------------------------------------------------------");
    }

}
