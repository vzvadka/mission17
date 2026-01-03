import java.util.Random;
import java.util.Scanner;

public class StreetRacing {
    public void participateInRace() {
        Scanner sc = new Scanner(System.in);
        MoneyManager money = MoneyManager.getInstance();

        System.out.print("Do you want to participate in a race?");
        String answer = sc.nextLine();

        if (answer.equals("yes")) {
            int cost = 3000;

            if (MoneyManager.getInstance().getTotalMoney() < cost) {
                System.out.println("Not enough money for race (you need 3000$).");
            }
            return;
        }
        Random random = new Random();
        int randomnum = random.nextInt(100);
        ;
        if (randomnum < 85) {
            System.out.println("You won the race!");
            money.addMoney(6000);
        } else {
            System.out.println("You lost the race ):");
        }
    }
}
