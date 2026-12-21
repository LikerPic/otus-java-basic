package ru.otus.java.basic.homeworks.hw05;

public class Main {
    public static void main(String[] args) {

        printLine("MORE!", 5);
        System.out.println("------------------------");

        int[] array = {1, 2, 3, 4, 5, 6, 7, 8, 9, 0, -1, 3, -4};
        printSpecialSum(array);
        System.out.println("------------------------");

        int[] array2 = new int[10];
        fillArray(array2, 13);
        System.out.println("------------------------");

        int[] array3 = {2, 3, 4, 5, 6, 7, 8, 9, 0, 10, -2, 4, -5};
        incrementArray(array3, 3);
        System.out.println("------------------------");

        int[] array4 = {3, 4, 5, 6, 7, 8, 9, 10, 0, 11, -4, 5, -6, 5};
        int[] array5 = {0, 4};
        int[] array6 = {-1, 0, 5, -6};
        compareHalvesOfArray(array4);
        compareHalvesOfArray(array5);
        compareHalvesOfArray(array6);
        System.out.println("------------------------");

        ///
        /// Доп. задание
        ///
        System.out.println("/// ");
        System.out.println("/// Доп. задание");
        System.out.println("/// ");
        System.out.println("*(1) СУММА МАССИВОВ:");
        int[][] b = new int[5][];
        b[0] = new int[]{1, 2, 3};
        b[1] = new int[]{1, 2};
        b[2] = new int[]{3, 5, -1, 4, 3};
        b[3] = new int[]{4, 5, 6, 7};
        b[4] = new int[]{1, 1, 1, 1, 1, 5};
        sumOfArrays(b);
        System.out.println("------------------------");

        System.out.println("*(2) ТОЧКА В МАССИВЕ:");
        int point;
        for (int i = 0; i < b.length; i++) {
            point = getArrayPoint(b[i]);
            printArray(b[i], point > 0 ? "POINT!: " : "<NONE>: ", point);
        }
        System.out.println("------------------------");

        System.out.println("*(3) ТИП СОРТИРОВКИ МАССИВА:");
        int orderType;
        String orderTypeUI;
        for (int i = 0; i < b.length; i++) {
            orderType = getOrderType(b[i]);
            orderTypeUI = orderType == 1 ? " ASC: " : (orderType == 2 ? "DESC: " : "NONE: ");
            printArray(b[i], orderTypeUI);
        }
        System.out.println("------------------------");

        System.out.println("*(4) ПЕРЕВОРОТ МАССИВА:");
        int[] res;
        for (int i = 0; i < b.length; i++) {
            res = getReverseArray(b[i]);
            printArray(b[i], " DIRECT: ");
            printArray(res, "REVERSE: ");
        }


    }

    public static void printLine(String line, int count) {

        for (int i = 0; i < count; i++) {
            System.out.println(line);
        }
    }

    public static void printSpecialSum(int[] a) {
        long sum;

        sum = 0;
        for (int i = 0; i < a.length; i++) { // IDE предлагает здесь использовать расширенный for
            if (a[i] > 5) sum += (long) a[i]; // IDE говорит, что здесь приведение типов необязательно
        }
        printArray(a);
        System.out.println("SUM5 = " + sum);

    }


    public static void printArray(int[] a) {
        printArray(a, "ARRAY", -1);
    }

    public static void printArray(int[] a, String label) {
        printArray(a, label, -1);
    }

    public static void printArray(int[] a, String label, int point) {
        System.out.print(label + "{");
        for (int i = 0; i < a.length; i++) {
            System.out.print((i > 0 ? "," : "") + (i == point ? "|" : "") + a[i]);
        }
        System.out.println("} ");
    }


    public static void fillArray(int[] a, int num) {
        for (int i = 0; i < a.length; i++) { // здесь можно использовать метод .fill()
            a[i] = num;
        }
        printArray(a);
    }

    public static void incrementArray(int[] a, int num) {

        System.out.println("INC = " + num);
        System.out.print("BEFORE: ");
        printArray(a);
        for (int i = 0; i < a.length; i++) {
            a[i] += num; // от переполнения не защищаемся, делаем по заданию
        }

        System.out.print("AFTER: ");
        printArray(a);
    }

    public static void compareHalvesOfArray(int[] a) {
        long sumL, sumR;
        printArray(a);
        if (a.length % 2 != 0) {
            System.out.println("Требуется массив с четным кол-вом элементов!");
            return;
        }

        sumL = 0;
        sumR = 0;
        for (int i = 0; i < a.length; i++) {
            if ((i + 1) <= (a.length / 2)) {
                sumL += a[i];
            } else {
                sumR += a[i];
            }
        }
        System.out.println("SumL = " + sumL);
        System.out.println("SumR = " + sumR);

        if (sumL > sumR) {
            System.out.println("ЛЕВАЯ половина массива больше правой.");
        } else if (sumR > sumL) {
            System.out.println("ПРАВАЯ половина массива больше правой.");
        } else {
            System.out.println("Обе половины массива ОДИНАКОВЫЕ.");
        }

    }

    public static void sumOfArrays(int[][] a) {
        int maxLen;

        maxLen = 0;
        for (int i = 0; i < a.length; i++) {
            maxLen = Math.max(maxLen, a[i].length);
        }
        if (maxLen == 0) {
            System.out.println("Сбой Матрицы...");
            return;
        }

        int[] res = new int[maxLen];
        java.util.Arrays.fill(res, 0); // инициализация нулями. Круче, чем учебный метод fillArray() выше =)

        for (int i = 0; i < a.length; i++) {
            printArray(a[i], i > 0 ? "+" : " ");
            for (int j = 0; j < a[i].length; j++) {
                res[j] += a[i][j];
            }
        }

        System.out.println("=>");
        printArray(res, "=");

    }

    // Возвращаемое значение:
    // <n> - номер элемента массива, являющимся точкой в массиве, разбивающей массив на два подмножества с одинаковой суммой
    // -1 - точка не найдена;
    public static int getArrayPoint(int[] a) {
        long sumL, sumR;
        int point;

        point = -1;
        sumL = 0;
        for (int i = 0; i < (a.length - 1); i++) {
            sumL += a[i];
            sumR = 0;
            for (int j = i + 1; j < a.length; j++) sumR += a[j];
            if (sumL == sumR) {
                point = i + 1;
                break;
            }
        }

        return point;
    }

    // Возвращаемое значение:
    // 0 - сортировки в массиве нет
    // 1 - массив отсортирован по возрастанию
    // 2 - массив отсортирован по убыванию
    public static int getOrderType(int[] a) {
        int orderType;

        orderType = 0;
        for (int i = 0; i < a.length - 1; i++) {
            if (a[i] == a[i + 1]) {
                orderType = 0;
                break;
            } // сортировки нет
            if (a[i] < a[i + 1]) {
                if (orderType == 2) {
                    orderType = 0;
                    break;
                }
                orderType = 1;
                continue;
            }
            if (a[i] > a[i + 1]) {
                if (orderType == 1) {
                    orderType = 0;
                    break;
                }
                orderType = 2;
                continue;
            }
        }

        return orderType;
    }

    // Возвращаемое значение:
    // int[] - ссылка на перевернутый массив относительно входного
    public static int[] getReverseArray(int[] a) {
        int[] res;
        res = new int[a.length];

        for (int i = 0; i < a.length; i++) res[a.length - i - 1] = a[i];

        return res;
    }

}
