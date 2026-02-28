package t5;

public class RevenueCalculator {

  
    public double calculateRevenue(String tier) {
        return getBasePrice(tier);
    }

  
    public double calculateRevenue(String tier, String[] addons) {
        double base = getBasePrice(tier);
        double addonTotal = getAddonTotal(addons);
        return base + addonTotal;
    }

   
    public double calculateRevenue(String tier, String[] addons, boolean yearly, int referrals) {

        double base = getBasePrice(tier);
        System.out.println("Base = " + (int) base);

        double addonTotal = getAddonTotal(addons);
        printAddonBreakdown(addons);

        double subtotal = base + addonTotal;
        System.out.println("Subtotal = " + (int) subtotal);

        double discount = 0;
        if (yearly) {
            discount = subtotal * 0.15;
            System.out.println("Yearly discount = " + (int) discount);
        }

        double afterDiscount = subtotal - discount;
        System.out.println("After discount = " + (int) afterDiscount);

        double referralBonus = referrals * 500;
        System.out.println("Referrals = +" + (int) referralBonus);

        double finalRevenue = afterDiscount + referralBonus;
        System.out.println("Final Revenue = " + (int) finalRevenue);

        return finalRevenue;
    }

  
    private double getBasePrice(String tier) {
        switch (tier.toUpperCase()) {
            case "BASIC":      return 3000;
            case "PRO":        return 8000;
            case "ENTERPRISE": return 20000;
            default:           return 0;
        }
    }


    private double getAddonTotal(String[] addons) {
        double total = 0;
        for (String addon : addons) {
            switch (addon.toUpperCase()) {
                case "STORAGE":    total += 2000;  break;
                case "SUPPORT":    total += 5000;  break;
                case "AI-MODULE":  total += 12000; break;
            }
        }
        return total;
    }


    private void printAddonBreakdown(String[] addons) {
        StringBuilder sb = new StringBuilder("Addons = ");
        double total = 0;
        for (int i = 0; i < addons.length; i++) {
            double price = getAddonPrice(addons[i]);
            total += price;
            sb.append((int) price);
            if (i < addons.length - 1) {
                sb.append(" + ");
            }
        }
        sb.append(" = " + (int) total);
        System.out.println(sb.toString());
    }

  
    private double getAddonPrice(String addon) {
        switch (addon.toUpperCase()) {
            case "STORAGE":   return 2000;
            case "SUPPORT":   return 5000;
            case "AI-MODULE": return 12000;
            default:          return 0;
        }
    }
}