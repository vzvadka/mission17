import java.util.Random;
import java.util.Scanner;

public class Casino {
    public void gamble() {
        Scanner sc = new Scanner(System.in);
        MoneyManager money = MoneyManager.getInstance();

        System.out.print("Enter amount for your bet: ");
        int bet = sc.nextInt();
        sc.nextLine();

        if (MoneyManager.getInstance().getTotalMoney() < bet)
        {
            System.out.println("Not enough money.");
            return;
        }

       Random random = new Random();
        int randomnum = random.nextInt(100);;

        if (randomnum < 65)
        {
            int win = bet * 2;
            money.addMoney(win);
            System.out.println("You won! +" + win + "$");
        } else {
            System.out.println("You lost your bet ):");
        }
    }
}