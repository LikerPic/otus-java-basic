package ru.otus.java.basic.homeworks.hw13;

/**
 * СПРАВОЧНК - типы дороги
 */
public enum RoadType {
    FOREST("Лес"),
    FLAT("Равнина"),
    MARSH("Болото");

    private String title;

    RoadType(String title) {
        this.title = title;
    }

    public String getTitle() {
        return this.title;
    }
}
