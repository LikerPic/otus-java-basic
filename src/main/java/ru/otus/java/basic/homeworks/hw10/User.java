package ru.otus.java.basic.homeworks.hw10;

public class User {
    private String surname;
    private String name;
    private String middleName;
    private short yob;
    String email;

    public User(String surname, String name, String middleName, short yob, String email) {
        // здесь бы добавить валидацию полей, но для этого надо генерить исключение и обрабатывать его,
        // но в этом модуле еще это не проходили

        this.surname = surname;
        this.name = name;
        this.middleName = middleName;
        this.yob = yob;
        this.email = email;
    }

    // Выводит карточку пользователя в консоль
    public void print() {
        System.out.printf("| %10s| %7s| %10s|", surname, name, middleName);
        System.out.printf(" %d|", yob);
        System.out.printf("%20s|\n", email);
    }

    public short getAge(short year) {
        return (short) (year - yob); // оператор "-" возвращает результат в (int), поэтому приходится делать приведение типов :(
    }

}
