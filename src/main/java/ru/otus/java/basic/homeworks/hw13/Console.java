package ru.otus.java.basic.homeworks.hw13;

public class Console {
    public static void infoStart() {
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %10s| %25s| %10s| %19s| %60s|\n", "Событие", "Параметр", "Результат", "Силы человека (у.е)", "Комментарий");
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
    }

    public static void infoEnd() {
        System.out.println("---------------------------------------------------------------------------------------------------------------------------------------");
    }

    /**
     * Вывод события и результата
     * @param event событие
     * @param par параметры события
     * @param isSuc признак успеха
     * @param comment комментарий
     * @param human объект Человека
     */
    public static void printEvent(String event, String par, boolean isSuc, String comment, Human human) {
        System.out.printf("| %10s| %25s| %10s|", event, par, isSuc ? "успех" : "ОШИБКА");
        System.out.printf(" %19d|", human.getStaminaCur());
        System.out.printf(" %60s|\n", comment);
    }
}
