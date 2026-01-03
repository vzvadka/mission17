import java.util.Random;
import java.util.Scanner;

public class BankRobbery {
    public void executeRobbery() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Do you want to make a robbery? ");
        String answer = sc.nextLine();

        if (answer.equals("yes")) {
            Random random = new Random();
            int randomnum = random.nextInt(100);
            MoneyManager money = MoneyManager.getInstance();

            if (randomnum < 80) {
                System.out.println("Robbery was successfull! +10,000$");
                money.addMoney(10000);
            } else {
                System.out.println("Robbery failed! -5,000$");
                money.withdrawMoney(5000);
            }
        } else {
            System.out.println("You decided not to make a robbery.");
        }
    }
}
