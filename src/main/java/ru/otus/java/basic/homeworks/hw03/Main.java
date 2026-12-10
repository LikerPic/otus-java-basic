package ru.otus.java.basic.homeworks.hw03;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        int a,b,c;
        boolean isInc;

        System.out.println("/// METHOD 1 ///");
        greetings();
        System.out.println("/// METHOD 2 ///");
        checkSign(2147483647,0,0); // это предельное положительное значение для int
        checkSign(2147483647,1,0); // проверка на переполнение int
        checkSign(-45,5,-2);
        System.out.println("/// METHOD 3 ///");
        setColor(); // TODO
        System.out.println("/// METHOD 4 ///");
        compareNumbers(); // TODO
        System.out.println("/// METHOD 5 ///");
        addOrSubtractAndPrint(5, -15, true);
        addOrSubtractAndPrint(5, -15, false);
        System.out.println("----------------");


        Scanner scanner = new Scanner(System.in);
        System.out.println("Введите число от 1 до 5:");
        int numMethod = scanner.nextInt();
        if(numMethod>=1 && numMethod<=5) {System.out.println("/// METHOD "+numMethod+" ///");}
        if(numMethod == 1) {
            greetings();
        }
        if(numMethod == 2) {
            a = ((int)(Math.random() * 200)) - 100;
            b = ((int)(Math.random() * 200)) - 100;
            c = ((int)(Math.random() * 200)) - 100;

            checkSign(a,b,c);
        }
        if(numMethod == 3) {
            setColor();
        }
        if(numMethod == 4) {
            compareNumbers();
        }
        if(numMethod == 5) {
            a = ((int)(Math.random() * 200)) - 100;
            b = ((int)(Math.random() * 200)) - 100;
            //isInc = (boolean)((int)Math.random()*100); // TODO
            addOrSubtractAndPrint(a, b, true);
        }

    }

    public static void greetings(){
        System.out.println("Hello");
        System.out.println("World");
        System.out.println("from");
        System.out.println("Java");
    }

    public static void checkSign(int a, int b, int c){
        long result;
        String comment;

        result = (long)a+(long)b+(long)c; // оперататор + для двух int дает результат int, что приводит к переполнению
        comment="Сумма положительная";
        if (result <0) {comment="Сумма отрицательная";}

        System.out.println(a + "+" + b + "+" + c + " = " + result + " - " + comment);

    }

    public static void setColor(){
        int data = 10;
        String comment;

        comment = "Зелёный";
        if (data <= 10) {comment="Красный";}
        if (data >10 && data <=20) {comment="Жёлтый";} //else if (data <=20 ) {comment="Жёлтый";}

        System.out.println(data + " - это " + comment);

    }

    public static void compareNumbers(){
        int a=-4;
        int b=50;
        String comment;

        comment="a<b";
        if(a>=b) {comment="a>=b";}

        System.out.println("{"+a+","+b+"} => " + comment);
    }

    public static void addOrSubtractAndPrint(int initValue, int delta, boolean increment){
        long res;

        if(increment){res = (long)initValue + (long)delta;}
        else {res = (long)initValue - (long)delta;}

        System.out.println((increment?"INC":"DEC")+ "(" + initValue + "," + delta + ") = " + res);
    }

}
