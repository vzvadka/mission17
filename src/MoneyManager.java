public class MoneyManager {
    private static MoneyManager instance;
    private int totalMoney = 0;

    private MoneyManager() {}

    public static MoneyManager getInstance() {
        if (instance == null) {
            instance = new MoneyManager();
        }
        return instance;
    }

    public void addMoney(int amount) {
        totalMoney += amount;
    }

    public int withdrawMoney(int amount) {
        if (totalMoney >= amount) {
            totalMoney -= amount;
            return amount;
        }
        else {
            System.out.println("You don't have enough money");
            return 0;
        }
    }

    public int getTotalMoney() {
        return totalMoney;
    }
}