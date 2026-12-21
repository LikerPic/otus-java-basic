package ru.otus.java.basic.homeworks.hw12;

public class Plate {
    private int foodMax; // максимальное кол-во еды, вмещаемое в тарелку, г.
    private int foodCur; // текущее кол-во еды в тарелке, г.

    public int getFoodMax() {
        return foodMax;
    }

    public int getFoodCur() {
        return foodCur;
    }

    public Plate(int foodMax) {
        this.foodMax = foodMax;
        this.foodCur = 0;
    }

    // положить в тарелку еду, массой foodToAdd грамм
    // Результат: признак успешности
    public boolean push(int foodToAdd) {
        boolean suc;
        String comment;

        comment = "";
        suc = false;
        if ((this.foodCur + foodToAdd) <= this.foodMax) {
            this.foodCur += foodToAdd;
            suc = true;
            comment = "В тарелку добавлено " + foodToAdd + " г. еды";
        } else {
            comment = "В тарелку не поместилось " + foodToAdd + " г. еды!";
        }

        Console.printEvent("PUSH", foodToAdd + " г.", suc, comment, this);

        return suc;
    }

    // вынуть из тарелки еду, массой foodToDec грамм
    // Результат: признак успешности
    public boolean pull(int foodToDec) {
        boolean suc;

        suc = false;
        if ((this.foodCur - foodToDec) >= 0) {
            this.foodCur -= foodToDec;
            suc = true;
        }

        return suc;
    }

}
