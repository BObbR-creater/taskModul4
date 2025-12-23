package middle;

import java.util.Scanner;

public class Main2 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.println("Введи стороны треугольника, а я скажу может ли существовать треугольник с такими сторонами. ");

        int a = scan.nextInt();
        int b = scan.nextInt();
        int c = scan.nextInt();

        if (a + b < c || a + c < b || c + b < a) {
            System.out.println("No, Сумма любых двух сторон треугольника не может быть меньше третьей стороны!");
        } else {
            System.out.println("Yes");
        }
    }
}
