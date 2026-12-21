package ru.otus.java.basic.homeworks.hw10;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {

        int count;
        User[] users = new User[10];
        short year = (short) LocalDate.now().getYear();

        System.out.println("///////////////////////////");
        System.out.println("/// ПОЛЬЗОВАТЕЛИ >40 л. ///");
        System.out.println("///////////////////////////");
        // Было логичным в классе User для поля "год рождения" использовать тип short,
        // но расплата за это то, что приходится везде делать приведение типа при использовании литерала
        // т.к. в java не предусмотрен суффикс для чисел типа short
        users[0] = new User("Иванов",   "Иван", "Иванович",  (short) 1958, "ivanov@gmail.ai");
        users[1] = new User("Петров",   "Петр", "Петрович",  (short) 1968, "petrov@gmail.ai");
        users[2] = new User("Сидоров",  "Сидр", "Сидорович", (short) 1978, "sidorov@gmail.ai");
        users[3] = new User("Галкин",   "Галк", "Галкович",  (short) 1988, "galkin@gmail.ai");
        users[4] = new User("Жезлов",   "Жезл", "Жезлович",  (short) 1998, "zhezlov@gmail.ai");
        users[5] = new User("Белоконь", "Конь", "",          (short) 2000, "belokon@yahoo.ai"); // не у всех бывает отчество
        users[6] = new User("Суворов",  "Сурь", "Сурьевич",  (short) 2010, "suvorov@yahoo.ai");
        users[7] = new User("Шарпов",   "Шарп", "Шарпович",  (short) 2020, "sharpov@yahoo.ai");
        users[8] = new User("Растов",   "Раст", "Растович",  (short) 1942, "rustov@yahoo.ai");
        users[9] = new User("Гоо",      "Го",   "Гоович",    (short) 1930, ""); // не у всех бывает email


        count = 0;
        System.out.println("-------------------------------------------------------------");
        System.out.printf("| %10s| %7s| %10s| %4s|%20s|\n", "Фамилия", "Имя", "Отчество", "Г.р.", "email");
        System.out.println("-------------------------------------------------------------");
        for (int i = 0; i < users.length; i++) {
            if (users[i].getAge(year) > 40) {
                users[i].print();
                count++;
            }
        }
        System.out.println("-------------------------------------------------------------");
        System.out.printf("Выведено %d из %d пользователей. Текущий год: %d\n", count, users.length, year);


        System.out.println("");
        System.out.println("");
        System.out.println("");
        System.out.println("///////////////");
        System.out.println("/// КОРОБКА ///");
        System.out.println("///////////////");

        Box box = new Box(20, "черный");
        box.printStart();
        box.printInfo();
        box.pull();
        box.open();
        box.pull();
        box.push("Кирпич");
        box.setColor("бирюза");
        box.close();
        box.push("шар");
        box.open();
        box.push("шар");
        box.pull();
        box.push("шар");
        box.close();
        box.setColor("белый");
        box.printEnd();
    }
}
