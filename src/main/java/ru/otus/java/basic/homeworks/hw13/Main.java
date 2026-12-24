package ru.otus.java.basic.homeworks.hw13;

public class Main {
    public static void main(String[] args){

        Human human = new Human("Майкл", 900);

        Car car = new Car("BMW", 50);
        Horse horse = new Horse("Тень", 3000);
        Bicycle bike = new Bicycle("Салют");
        Jeep jeep = new Jeep("Монстр", 200);

        human.travel(RoadType.FLAT, 100, car);
        human.travel(RoadType.FLAT, 15, bike);
        human.travel(RoadType.FOREST, 10, car);
        human.travel(RoadType.FOREST, 10, horse);
        human.travel(RoadType.MARSH, 5, horse);
        human.travel(RoadType.MARSH, 5, jeep);
        human.travel(RoadType.MARSH, 15);
        human.travel(RoadType.FOREST, 15);
        human.travel(RoadType.FLAT, 50);
        human.travel(RoadType.FLAT, 150,car);
    }
}
