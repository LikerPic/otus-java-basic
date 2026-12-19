package ru.otus.java.basic.homeworks.hw11;

public class Horse extends Animal {
    public Horse(String name, int speedRun, int speedSwim, int stamina) {
        super("Лошадь", name, speedRun, speedSwim, stamina, 4); // по условию все лошади тратят выносливость со скоростью 4 ед./м
    }
}
