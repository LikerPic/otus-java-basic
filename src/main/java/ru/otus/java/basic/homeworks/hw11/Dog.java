package ru.otus.java.basic.homeworks.hw11;

public class Dog extends Animal {
    public Dog(String name, int speedRun, int speedSwim, int stamina) {
        super("Собака", name, speedRun, speedSwim, stamina, 2); // по условию все собаки тратят выносливость со скоростью 2 ед./м
    }
}
