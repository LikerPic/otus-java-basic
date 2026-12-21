package ru.otus.java.basic.homeworks.hw10;

// Класс Коробка... и этим всё сказано :)
public class Box {
    private int volume;     // объем коробки (литры)
    private String color;   // цвет (произвольный тест)
    private String content; // текущее содержимое коробки (произвольный текст)
    private boolean isOpen; // текущее состояние коробки


    public void setColor(String newColor) {

        this.color = newColor;
        printAction("COLOR",newColor,true, "Коробка перекрашена в "+newColor);
    }

    public Box(int vol, String color) {
        this.volume = vol;
        this.isOpen = false;
        this.content = "";
        this.color = color;
    }

    public void printStart() {
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
        System.out.printf("| %10s| %10s| %10s|", "Событие", "Параметр", "Результат");
        System.out.printf(" %5s| %10s| %10s| %20s| %60s|\n", "Объем", "Статус", "Цвет", "Содержимое","Комментарий");
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
    }
    public void printEnd() {
        System.out.println("--------------------------------------------------------------------------------------------------------------------------------------------------------");
    }


    // вывод статуса коробки
    public void printInfo() {
        printAction("INFO","",true,"");
        //System.out.printf("PRINT: коробка %d л. %s, цвет %s, содержимое: %s\n", volume, isOpen ? "открыта" : "закрыта", color != "" ? color : "<не задан>", content != "" ? content : "<отсутствует>");
    }

    // вывод события и результата
    public void printAction(String action, String par, boolean isSuc, String comment) {
        System.out.printf("| %10s| %10s| %10s|", action, par, isSuc?"успех":"ОШИБКА");
        System.out.printf(" %5d| %10s| %10s| %20s| %60s|\n", volume, isOpen ? "открыта" : "закрыта", color != "" ? color : "<не задан>", content != "" ? content : "<отсутствует>",comment);
    }


    // открыть коробку
    public void open() {
        isOpen = true;
        printAction("OPEN","",true, "Коробка открыта");
    }

    // закрыть коробку
    public void close() {
        isOpen = false;
        printAction("CLOSE","",true, "Коробка закрыта");
    }

    // положить предмет в коробку
    public void push(String newContent) {
        boolean res;
        String comment;

        res = false;
        comment = "";
        if (isOpen) {
            if (content != "") {
                comment = "НЕЛЬЗЯ положить " + newContent + "! В коробке уже лежит " + content;
            } else {
                content = newContent;
                res = true;
                comment = "\"" + newContent + "\" помещен в коробку";
            }
        } else {
            comment = "Коробку надо сначала открыть";
        }
        printAction("PUSH", newContent, res, comment);
        //System.out.println(" PUSH: " + res);
    }

    // вытащить предмет из коробки
    public void pull() {
        String curContent = content;
        boolean res;
        String comment;

        res = false;
        comment = "";
        if (isOpen) {
            if (content == "") {
                comment = "Коробка пуста";
            } else {
                res = true;
                content = "";
                comment = "\"" + curContent + "\" извлечен из коробки";
            }
        } else {
            comment = "Коробку надо сначала открыть";
        }

        //System.out.println(" PULL: " + res);
        printAction("PULL","", res, comment);
    }


}
