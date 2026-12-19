package ru.otus.java.basic.homeworks.hw11;

public class Cat extends Animal {
    public Cat(String name, int speedRun, int stamina) {
        // альтернатива: здесь можно было и через сеттер сделать
        super("Кот", name, speedRun, 0, stamina, 0);
    }
}
