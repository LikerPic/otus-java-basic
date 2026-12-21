package ru.otus.java.basic.homeworks.hw12;

public class Main {
    public static void main(String[] args) {

        int standartPortion = 300; // стандартная порция еды (г) для добавления в тарелку

        Console.infoStart();
        Plate plate = new Plate(1000);
        plate.push(1000);

        // соберем наших голодных котов
        Cat[] cats = new Cat[5];
        cats[0] = new Cat("Барсик", 300);
        cats[1] = new Cat("Дохляк", 10);
        cats[2] = new Cat("Шустрик", 50);
        cats[3] = new Cat("Титан", 1000);
        cats[4] = new Cat("Эстет", 100);


        // накормим всех котов
        boolean hasHungryCat;
        do {
            hasHungryCat = false;
            for (int i = 0; i < cats.length; i++) {
                if (cats[i].isHungry()) {
                    if (!cats[i].feed(plate)) {
                        hasHungryCat = true; // еды не хватило, кот остался голоден
                    }
                }
            }
            if (hasHungryCat) {
                Console.printEvent("INFO", "", true, "Остались голодные коты. Нужно добавить еду в тарелку", plate);
                if (!plate.push(standartPortion)) {
                    int foodToAdd;
                    foodToAdd = plate.getFoodMax() - plate.getFoodCur();
                    // стандартная порция не влезла в тарелку... положим нужную порцию до полной тарелки
                    if (!plate.push(foodToAdd)) {
                        System.out.println("Сбой Матрицы...");
                    }
                }
            }
        }
        while (hasHungryCat);

        Console.infoEnd();
    }
}
