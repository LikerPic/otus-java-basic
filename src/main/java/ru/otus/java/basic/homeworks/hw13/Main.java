package ru.otus.java.basic.homeworks.hw13;

public class Main {
    public static void main(String[] args) {

        Human human =  new Human(  "Майкл", 900);
        Car car =      new Car(    "BMW", 200);
        Horse horse =  new Horse(  "Тень", 3000);
        Bicycle bike = new Bicycle("Салют");
        Jeep jeep =    new Jeep(   "Монстр");

        Console.infoStart();
        Transport[] transports = new Transport[4];
        transports[0] = car;
        transports[1] = jeep;
        transports[2] = bike;
        transports[3] = horse;

        for (Transport tran : transports) {
            Console.printEvent("INFO", tran.getTranType().getTitle() + " ["+tran.getName()+"]", true,  " запас хода [" + tran.getDistRest() + " км]", human);
        }

        // {VEHICLE, DISTANCE, ROAD_TYPE, GET_OUT}
        int[][] script = {
                {0, 40, 1, 1},
                {1, 15, 1, 1},
                {0, 10, 0, 1},
                {3, 10, 0, 0},
                {3, 5,  2, 1},
                {2, 5,  2, 1},
                {-1,15, 2, 1},
                {-1,15, 0, 0},
                {-1,40, 1, 1},
                {0, 150,1, 1},
                {-1,5,  0, 1},
                {2, 5,  1, 0},
                {1, 5,  1, 1},
                {0, 15, 1, 1},
                {-1,15, 1, 1},
                {2, 15, 1, 1},
                {0, 10, 1, 1}
        };

        for(int[] section : script) {

            if(section[0]>=0) human.getOnTransport(transports[section[0]]); // встаем на транспорт
            human.travel(RoadType.values()[section[2]],section[1]);         // движемся
            if(section[3]>0) human.getOutTransport();                       // сходим с транспорта
        }

        /*
        human.travel(RoadType.FLAT,   40, car);     human.getOutTransport();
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
        */


        Console.infoEnd();
    }
}
