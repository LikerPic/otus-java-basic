package ru.otus.java.basic.homeworks.hw07;

public class Main {
    public static void main(String[] args){
        int[][] array = new int [5][5];

        array[0] = new int[] {4,5,-2,0,-13};
        array[1] = new int[] {100,-100,3,1,203};
        array[2] = new int[] {3,-500,2,-1,-2};
        array[3] = new int[] {-4,-5,-6,-7,-8};
        array[4] = new int[] {1,2,3,4,5};

        System.out.println("(1) СУММА ПОЛОЖИТЕЛЬНЫХ ЭЛЕМЕНТОВ");
        long sum;
        sum = sumOfPositiveElements(array);
        printMatrix(array);
        System.out.println("СУММА ПОЛОЖИТЕЛЬНЫХ = " + sum);
        System.out.println("-------------------------------------------");

        System.out.println("(2) ГЕНЕРАЦИЯ КВАДРАТА ИЗ `*`");
        int size = 7;
        printSquare(size,"*");
        System.out.println("Размер стороны: " + size);
        System.out.println("-------------------------------------------");

        System.out.println("(3) ЗАНУЛЕНИЕ ДИАГОНАЛИ МАТРИЦЫ");
        int[][] arrayRes;
        arrayRes = getZeroDiagonal(array);
        System.out.println("Исходная матрица:");
        printMatrix(array);
        System.out.println("Результат:");
        printMatrix(arrayRes);
        System.out.println("-------------------------------------------");

        System.out.println("(4) МАКСИМАЛЬНЫЙ ЭЛЕМЕНТ МАТРИЦЫ");
        printMatrix(array);
        System.out.println("МАКСИМАЛЬНЫЙ ЭЛЕМЕНТ: " + getMaxEl(array));
        System.out.println("-------------------------------------------");

        System.out.println("(5) СУММА ЭЛЕМЕНТОВ ВТОРОЙ СТРОКИ");
        int[][] array2 = new int[][] {{10,8,-1,0,-10}};
        System.out.println("Вариант 5.1:");
        printMatrix(array);
        System.out.println("Сумма 2й строки: " + getSumLine(array,1));
        System.out.println("Вариант 5.2:");
        printMatrix(array2);
        // По условию метод должен вернуть -1 если 2й строки нет.
        // По такой постановке нельзя определить "-1" - это сумма строки или отсутствие строки
        System.out.println("Сумма 2й строки: " + getSumLine(array2,1));
    }

    // Возвращаемое значение:
    // sum - сумма положительных элементов из входного двумерного массива
    public static long sumOfPositiveElements(int[][] a){
        long sum;

        sum=0;
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                if(a[i][j]>0) sum+=a[i][j];
            }
        }

        return sum;

    }

    public static void printMatrix(int[][] a){

        for(int i=0;i<a.length;i++){
            System.out.print("{");
            for(int j=0;j<a[i].length;j++){
                System.out.printf("%s%4d",(j>0?",":""), a[i][j]);
            }
            System.out.println("}");
        }
    }

    public static void printSquare(int size,String symb){

        for(int i=0;i<size;i++){
            for(int j=0;j<size;j++){
                System.out.print(symb);
            }
            System.out.print("\n");
        }
    }

    // Исходный массив не портится
    // Результат возвращается aRes
    public static int[][] getZeroDiagonal(int[][] a){

        int[][] aRes;

        aRes = new int [a.length][];
        for(int i=0;i<a.length;i++){
            aRes[i] = new int [a[i].length];
            for(int j=0;j<a[i].length;j++){
                aRes[i][j] = (j==i? 0 : a[i][j]);
            }
        }

        return aRes;
    }

    // Возвращаемое значение:
    // int res - максимальный элемент массива
    public static int getMaxEl(int[][] a){

        int res;

        res=a[0][0];
        for(int i=0;i<a.length;i++){
            for(int j=0;j<a[i].length;j++){
                res = Math.max(res,a[i][j]);
            }
        }

        return res;
    }

    //Вход:
    // int[][] a - двумерный массив
    // int line  - номер строки (начиная с 0) массива для суммирования
    //
    //Выход:
    // long res - сумма элементов строки line или [-1] если строки нет
    public static long getSumLine(int[][] a,int line) {
        long res;

        if( (a.length-1) < line) return -1; // java не поддерживает разреженные массивы, поэтому можно проверить просто на общую длину
        res=0;
        for(int i=0;i<a[line].length;i++) res+=a[line][i];

        return res;
    }

}
