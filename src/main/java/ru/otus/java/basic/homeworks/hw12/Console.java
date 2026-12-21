package ru.otus.java.basic.homeworks.hw12;

public class Console {
    public static void infoStart() {
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %10s| %20s| %10s| %19s| %60s|\n", "Событие", "Параметр", "Результат", "Корм в тарелке, г.", "Комментарий");
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------");
    }

    public static void infoEnd() {
        System.out.println("----------------------------------------------------------------------------------------------------------------------------------");
    }

    // вывод события и результата
    public static void printEvent(String event, String par, boolean isSuc, String comment, Plate plate) {
        System.out.printf("| %10s| %20s| %10s|", event, par, isSuc ? "успех" : "ОШИБКА");
        System.out.printf(" %19d|", plate.getFoodCur());
        System.out.printf(" %60s|\n", comment);
    }
}
