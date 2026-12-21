package ru.otus.java.basic.homeworks.hw12;

public class Cat {

    private String name;    // кличка кота
    private int appetite;   // аппетит - сколько кот может съесть еды за раз (грамм)
    private boolean isFull; // признак, сыт ли кот

    public Cat(String name, int appetite) {
        this.name = name;
        this.appetite = appetite;
        this.isFull = false;
    }

    public boolean isHungry() {
        return !isFull;
    }

    // Покормить кота едой из тарелки plate.
    // Если еды коту хватает, то уменьшает кол-во еды в тарелке
    // Возвращает:
    // boolean - успешность, хватило ли еды коту
    public boolean feed(Plate plate) {
        boolean suc;

        suc = false;
        if (this.isFull) {
            Console.printEvent("FEED", name + " [" + appetite + "]", false, name + " не голоден!", plate);
            return false;
        }
        if (this.appetite <= plate.getFoodCur()) { // кот голоден и ему хватает еды в тарелке
            plate.pull(this.appetite);
            this.isFull = true;
            Console.printEvent("FEED", name + " [" + appetite + "]", true, name + " покушал " + this.appetite + " г. еды [СЫТ]", plate);
            suc = true;
        } else {
            Console.printEvent("FEED", name + " [" + appetite + "]", false, name + " НЕ хватило еды [ГОЛОДЕН]", plate);
        }

        return suc;
    }
}
