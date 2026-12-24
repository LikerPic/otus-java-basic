package ru.otus.java.basic.homeworks.hw13;

public class Main {
    public static void main(String[] args) {

        Human human =  new Human("Майкл", 900);
        Car car =      new Car("BMW", 200);
        Horse horse =  new Horse("Тень", 3000);
        Bicycle bike = new Bicycle("Салют");
        Jeep jeep =    new Jeep("Монстр");

        Console.infoStart();
        Transport[] transports = new Transport[4];
        transports[0] = car;
        transports[1] = jeep;
        transports[2] = bike;
        transports[3] = horse;

        for (Transport tran : transports) {
            Console.printEvent("INFO", tran.getTranType().getTitle() + " ["+tran.getName()+"]", true,  " запас хода [" + tran.getDistRest() + " км]", human);
        }

        human.travel(RoadType.FLAT,   40, car);
        human.travel(RoadType.FLAT,   15, bike);
        human.travel(RoadType.FOREST, 10, car);
        human.travel(RoadType.FOREST, 10, horse);
        human.travel(RoadType.MARSH,  5,  horse);
        human.travel(RoadType.MARSH,  5,  jeep);
        human.travel(RoadType.MARSH,  15);
        human.travel(RoadType.FOREST, 15);
        human.travel(RoadType.FLAT,   40);
        human.travel(RoadType.FLAT,   150, car);
        human.travel(RoadType.FOREST, 5);
        human.travel(RoadType.FLAT,   5, bike);
        human.travel(RoadType.FLAT,   5, jeep);
        human.travel(RoadType.FLAT,   15, car);
        human.travel(RoadType.FLAT,   15);
        human.travel(RoadType.FLAT,   15, bike);
        human.travel(RoadType.FLAT,   10, car);

        Console.infoEnd();
    }
}
