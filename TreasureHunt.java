import java.util.Scanner;
class TreasureHunt {
    public static void main(String[] args) {
        int health = 100;
        int coin = 0;
        boolean gameover = false;
        Scanner sc = new Scanner(System.in);
        System.out.println("===Treasure Hunt===");
        System.out.print("you start with health" + health);
        System.out.println(" and coin:" + coin);
        System.out.println("1.fight");
        System.out.println("2.search");
        System.out.println("3.rest");
        System.out.println("4.check");
        System.out.println("5.quit");
        System.out.println("Enter your choice");
        int choice = sc.nextInt();
        while (coin < 100 && health > 0) {
            if (choice == 1) {
                health -= 20;
                coin += 10;
                System.out.println("health:"+health+",coin:"+coin);
            } else if (choice == 2) {
                health -= 10;
                coin += 20;
                System.out.println("health:"+health+",coin:"+coin);
            } else if (choice == 3) {
                health += 15;
                coin -= 5;
                System.out.println("health:"+health+",coin:"+coin);
            } else if (choice == 4) {
                System.out.println("health:" + health);
                System.out.println("coin:" + coin);
                System.out.println("health:"+health+",coin:"+coin);
                continue;
            } else if (choice == 5) {
                System.out.println("Good bye");
                break;
            } else {
                System.out.println("invalid choice");
                continue;
            }
        }
        if (health <= 0) {
            System.out.println("lose");
        }
        if (coin >= 100) {
            System.out.println("win");
        }
    }
}

