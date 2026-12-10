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
        setColor();
        System.out.println("/// METHOD 4 ///");
        compareNumbers();
        System.out.println("/// METHOD 5 ///");
        addOrSubtractAndPrint(5, -15, true);
        addOrSubtractAndPrint(5, -15, false);
        System.out.println("----------------");


        Scanner scanner = new Scanner(System.in);
        while(true) {
            System.out.println("Введите число от 1 до 5 (0 => выход):");
            int numMethod = scanner.nextInt();
            if (numMethod >= 1 && numMethod <= 5) {
                System.out.println("/// METHOD " + numMethod + " ///");
            }
            else if(numMethod == 0) break;
            else continue;

            if (numMethod == 1) {
                greetings();
            }
            if (numMethod == 2) {
                a = ((int) (Math.random() * 200)) - 100;
                b = ((int) (Math.random() * 200)) - 100;
                c = ((int) (Math.random() * 200)) - 100;

                checkSign(a, b, c);
            }
            if (numMethod == 3) {
                a = (int) (Math.random() * 30);
                setColor(a);
            }
            if (numMethod == 4) {
                a = ((int) (Math.random() * 200)) - 100;
                b = ((int) (Math.random() * 200)) - 100;
                compareNumbers(a,b);
            }
            if (numMethod == 5) {
                a = ((int) (Math.random() * 200)) - 100;
                b = ((int) (Math.random() * 200)) - 100;
                isInc = Math.random() < 0.5; // нагуглено
                addOrSubtractAndPrint(a, b, isInc);
            }
        } // while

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
        setColor(data);
    }

    public static void setColor(int data) {
        String comment;

        comment = "Зелёный";
        if (data <= 10) {comment="Красный";}
        if (data >10 && data <=20) {comment="Жёлтый";} //else if (data <=20 ) {comment="Жёлтый";}

        System.out.println(data + " - это " + comment);
    }



    public static void compareNumbers(){
        int a=-4;
        int b=50;
        compareNumbers(a,b);
    }

    public static void compareNumbers(int a,int b){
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
