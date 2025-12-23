package middle;

import java.util.Scanner;

public class Main4 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.println("Введит параметры для a,b,c: ");
        int a = scanner.nextInt();
        int b = scanner.nextInt();
        int c = scanner.nextInt();

        int D = b * b - 4 * a * c;

        if(D >= 0){
            System.out.println("Есть действительные корни! D = " + D);
        } else {
            System.out.println("Нет действительных корней, D = " + D);
        }

    }
}
