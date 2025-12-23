package middle;

import java.util.Scanner;

public class Main3 {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        String products = scan.nextLine();

        boolean eggs = products.contains("яйца");
        boolean milk = products.contains("молоко");
        boolean coffee = products.contains("кофе");

        System.out.println("Можно приготовить:");

        if (eggs && milk) {
            System.out.println("омлет");
        } else if (eggs) {
            System.out.println("яичницу");
        } else if (coffee && milk) {
            System.out.println("кофе");
        } else if ( !(eggs && milk) && !eggs && !(coffee && milk)) {
            System.out.println("ничего");
        }
    }
}


