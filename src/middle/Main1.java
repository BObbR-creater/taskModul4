package middle;

import java.util.Scanner;

public class Main1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Введи большее число: ");
        double a = scanner.nextDouble();

        System.out.println("Введи меньшее число: ");
        double b = scanner.nextDouble();

        double multiple = a % b;

        if (multiple>0) {
            System.out.println("Число не кратно, остаток = " +multiple);
        } else {
            System.out.println("Число кратно ");
        }
    }
}

