import java.util.Scanner;

public class Main {
public static void main(String[] args) {
    MoneyManager money = MoneyManager.getInstance();
    money.addMoney(15000);

    BankRobbery robbery = new BankRobbery();
    Casino casino = new Casino();
    StreetRacing race = new StreetRacing();

    boolean isPlayerNeedMoreMoney = true;
    Scanner sc = new Scanner(System.in);

    while (isPlayerNeedMoreMoney) {
        System.out.println("your ballance:" + money.getTotalMoney());
        System.out.println("choose an action:");
        System.out.println("1 - Bank Robbery");
        System.out.println("2 - Gambling in casino");
        System.out.println("3 - Street Racing");

        int choice = sc.nextInt();
        sc.nextLine();
        if (choice == 1) {
            robbery.executeRobbery();
        } else if (choice == 2) {
            casino.gamble();
        }
        else 2if (choice == 3) {
            race.participateInRace();
        }

    }
}}
