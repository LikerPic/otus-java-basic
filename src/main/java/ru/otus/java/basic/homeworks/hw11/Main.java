package ru.otus.java.basic.homeworks.hw11;

public class Main {

    public static void main(String[] args) {

        Cat cat = new Cat("Барсик", 4, 30);
        Dog dog = new Dog("Рекс", 3, 2, 50);
        Dog dogRocket = new Dog("Ракета", 2, 5, 120);
        Horse horse = new Horse("Тень", 10, 2, 500);


        Animal.infoStart();
        cat.info();
        dog.info();
        horse.info();
        dogRocket.info();

        cat.run(3);
        dog.run(3);
        horse.run(3);

        cat.run(20);
        dog.run(20);
        horse.run(20);

        cat.run(7); // пограничное значение. Потратим силы под ноль.
        dog.run(40); // превысим запас оставшегося хода
        horse.run(40);

        cat.run(10); // здесь уже сил нет изначально
        dog.run(10); // здесь они уже закончились еше в прошлый раз
        horse.run(10);

        cat.swim(5);
        dogRocket.swim(5);
        horse.swim(5);

        dogRocket.swim(100);
        horse.swim(100);

        Animal.infoEnd();
    }
}
