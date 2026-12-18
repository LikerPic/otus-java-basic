package ru.otus.java.basic.homeworks.hw10;

// Класс Коробка... и этим всё сказано :)
public class Box {
    private int volume;     // объем коробки (литры)
    private String color;   // цвет (произвольный тест)
    private String content; // текущее содержимое коробки (произвольный текст)
    private boolean isOpen; // текущее состояние коробки


    public void setColor(String newColor) {

        this.color = newColor;
        System.out.printf("COLOR: коробка перекрашена в %s\n", newColor);
    }

    public Box(int vol, String color) {
        this.volume = vol;
        this.isOpen = false;
        this.content = "";
        this.color = color;
    }

    // вывод статуса коробки
    public void print() {
        System.out.printf("PRINT: коробка %d л. %s, цвет %s, содержимое: %s\n", volume, isOpen ? "открыта" : "закрыта", color != "" ? color : "<не задан>", content != "" ? content : "<отсутствует>");
    }

    // открыть коробку
    public void open() {
        isOpen = true;
        System.out.println(" OPEN: коробка открыта.");
    }

    // закрыть коробку
    public void close() {
        isOpen = false;
        System.out.println("CLOSE: коробка закрыта.");
    }

    // положить предмет в коробку
    public void push(String newContent) {
        String res;

        res = "";
        if (isOpen) {
            if (content != "") {
                res = "НЕЛЬЗЯ положить " + newContent + "! В коробке уже лежит " + content + ".";
            } else {
                content = newContent;
                res = "\"" + newContent + "\" помещен в коробку.";
            }
        } else {
            res = "ОШИБКА заполнения! Коробку надо сначала открыть.";
        }

        System.out.println(" PUSH: " + res);
    }

    // вытащить предмет из коробки
    public void pull() {
        String curContent = content;
        String res;

        res = "";
        if (isOpen) {
            if (content == "") {
                res = "ОШИБКА извлечения! Коробка пуста.";
            } else {
                res = "\"" + curContent + "\" извлечен из коробки.";
                content = "";
            }
        } else {
            res = "ОШИБКА извлечения! Коробку надо сначала открыть.";
        }

        System.out.println(" PULL: " + res);
    }


}
