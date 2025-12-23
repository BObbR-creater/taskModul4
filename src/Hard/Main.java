package Hard;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Площадь чего будем искать? Прямоугольника, Треугольника или Круга? ");
        String S = scanner.next();
        switch (S) {
            case ("прямоугольник"): {
                System.out.println("Введите значения для a и b: ");
                int a = scanner.nextInt();
                int b = scanner.nextInt();
                int ploshad = a * b;
                System.out.println("Площадь прямоугольника = " + ploshad);
                break;
            }
            case ("треугольник"): {
                System.out.println("Введите значения для a и h: ");
                int a = scanner.nextInt();
                int h = scanner.nextInt();
                int ploshad = (a * h) / 2;
                System.out.println("Площадь треугольника = " + ploshad);
                break;
            }
            case ("круг"): {
                System.out.println("Введите значения для r: ");
                int a = scanner.nextInt();
                double pi = Math.PI;
                double ploshad = (a * a) * pi;
                System.out.println("Площадь круга = " + ploshad);
                break;
            }
        }
    }
}