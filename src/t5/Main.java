package t5;

public class Main {

    public static void main(String[] args) {

        RevenueCalculator calc = new RevenueCalculator();

        String tier = "PRO";
        String[] addons = {"STORAGE", "AI-MODULE"};
        boolean yearly = true;
        int referrals = 4;

        calc.calculateRevenue(tier, addons, yearly, referrals);
    }
}