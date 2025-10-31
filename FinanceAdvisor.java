

import java.text.NumberFormat;
import java.util.*;

public class FinanceAdvisor {

    
    record Expert(
            int id,
            String name,
            String title,
            String specialty,
            String shortBio,
            double minSalarySuggestion   
    ) {}

    private static final List<Expert> EXPERTS = List.of(
            new Expert(1, "Amit Sharma", "Senior Equity Trader",
                    "Stock Market & Intraday",
                    "12+ yrs at BSE, avg. 22% CAGR, focuses on high-growth mid-caps.",
                    60_000),

            new Expert(2, "Priya Mehta", "Mutual Fund Specialist",
                    "SIP & Tax-Saving Funds",
                    "CFA, manages ₹450 Cr AUM, loves diversified equity + debt mix.",
                    30_000),

            new Expert(3, "Rohan Kapoor", "Index Fund Evangelist",
                    "Passive Investing",
                    "Ex-Google, runs a popular finance blog, 0% active management fee.",
                    20_000),

            new Expert(4, "Neha Verma", "Crypto & DeFi Advisor",
                    "Digital Assets",
                    "Early Bitcoin adopter, teaches risk-managed crypto portfolios.",
                    80_000),

            new Expert(5, "Vikram Singh", "Real-Estate Consultant",
                    "Property & REITs",
                    "15 yrs in commercial & residential, specializes in Tier-2 cities.",
                    1_00_000),

            new Expert(6, "Sanya Gupta", "Hybrid Wealth Manager",
                    "Stocks + Gold + PPF",
                    "SEBI-registered, builds balanced portfolios for all salary bands.",
                    0)   
    );

    private static final NumberFormat INR = NumberFormat.getCurrencyInstance(new Locale("en", "IN"));


    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("=== Personal Finance & Investment Advisor ===\n");

        double salary = readPositiveDouble(sc, "Enter your monthly take-home salary (₹): ");

        
        double needs   = salary * 0.50;
        double wants   = salary * 0.30;
        double savings = salary * 0.20;

        System.out.println("\n--- Recommended Monthly Budget (50-30-20 rule) ---");
        System.out.println("Needs  (essentials) : " + formatINR(needs));
        System.out.println("Wants  (lifestyle)  : " + formatINR(wants));
        System.out.println("Savings/Investments : " + formatINR(savings));
        System.out.println();

        
        printGeneralInvestmentIdeas(salary, savings);

      
        System.out.println("\nWant a **personalized plan** from a finance expert?");
        if (yesNo(sc, "Type Y or N: ")) {
            chooseExpertAndGivePlan(sc, salary, savings);
        } else {
            System.out.println("\nThank you! Stick to the budget & start investing the savings amount.");
        }

        System.out.println("\n=== End of Session ===");
        sc.close();
    }

   

    private static double readPositiveDouble(Scanner sc, String prompt) {
        double value;
        while (true) {
            System.out.print(prompt);
            try {
                value = Double.parseDouble(sc.nextLine().trim());
                if (value > 0) break;
                System.out.println("Please enter a positive number.");
            } catch (NumberFormatException e) {
                System.out.println("Invalid number, try again.");
            }
        }
        return value;
    }

    private static boolean yesNo(Scanner sc, String prompt) {
        while (true) {
            System.out.print(prompt);
            String ans = sc.nextLine().trim().toLowerCase();
            if (ans.equals("y") || ans.equals("yes")) return true;
            if (ans.equals("n") || ans.equals("no")) return false;
            System.out.println("Please answer with Y or N.");
        }
    }

    private static String formatINR(double amount) {
        return INR.format(amount);
    }

    
    private static void printGeneralInvestmentIdeas(double salary, double savings) {
        System.out.println("--- Quick Investment Ideas (based on salary) ---");
        if (salary < 30_000) {
            System.out.println("• Start a Recurring Deposit (RD) or SIP of ₹1,000–2,000 in a liquid fund.");
            System.out.println("• Build an emergency fund first (3-6 months of expenses).");
        } else if (salary < 60_000) {
            System.out.println("• 50% of savings → Equity Mutual Fund SIP (large-cap).");
            System.out.println("• 30% → Debt fund / PPF for safety.");
            System.out.println("• 20% → Gold ETF or Sovereign Gold Bond.");
        } else if (salary < 1_00_000) {
            System.out.println("• 40% → Diversified Equity Funds (large + mid-cap).");
            System.out.println("• 30% → Index Funds (Nifty 50 / Sensex).");
            System.out.println("• 20% → PPF / NPS for retirement.");
            System.out.println("• 10% → Direct stocks (after research).");
        } else {
            System.out.println("• 35% → Active Equity (large, mid, small).");
            System.out.println("• 25% → Index + Sector funds.");
            System.out.println("• 20% → Debt + Gold.");
            System.out.println("• 20% → Alternative (REITs, Crypto, Startup Angel – high risk).");
        }
        System.out.println();
    }

  
    private static void chooseExpertAndGivePlan(Scanner sc, double salary, double savings) {
        System.out.println("--- Choose an Expert (type the number) ---");
        List<Expert> eligible = new ArrayList<>();
        for (Expert e : EXPERTS) {
            if (salary >= e.minSalarySuggestion) {
                eligible.add(e);
                System.out.printf("%d. %s – %s%n   %s%n%n", e.id, e.name, e.title, e.shortBio);
            }
        }
        if (eligible.isEmpty()) {
            System.out.println("No expert matches your salary range yet. Consider the general ideas above.");
            return;
        }

        int choice = readIntInRange(sc, "Enter expert number: ", 1, 99);
        Expert selected = eligible.stream()
                .filter(e -> e.id == choice)
                .findFirst()
                .orElse(null);

        if (selected == null) {
            System.out.println("Invalid selection. Session ends.");
            return;
        }

        System.out.println("\nYou selected: " + selected.name + " (" + selected.title + ")");
        givePersonalizedPlan(selected, salary, savings);
    }

    private static int readIntInRange(Scanner sc, String prompt, int min, int max) {
        int val;
        while (true) {
            System.out.print(prompt);
            try {
                val = Integer.parseInt(sc.nextLine().trim());
                if (val >= min && val <= max) return val;
                System.out.println("Please enter a number between " + min + " and " + max + ".");
            } catch (NumberFormatException e) {
                System.out.println("Not a valid number.");
            }
        }
    }

    private static void givePersonalizedPlan(Expert expert, double salary, double savings) {
        System.out.println("\n=== Personalized Investment Plan ===");
        System.out.println("Expert: " + expert.name + " – " + expert.specialty);
        System.out.println("Monthly investible amount: " + formatINR(savings));

       
        switch (expert.id) {
            case 1 -> {
                double direct = savings * 0.60, mf = savings * 0.30, cash = savings * 0.10;
                System.out.println("• 60% Direct stocks (high-growth mid-caps) : " + formatINR(direct));
                System.out.println("• 30% Large-cap mutual fund SIP          : " + formatINR(mf));
                System.out.println("• 10% Cash for opportunities            : " + formatINR(cash));
            }
            case 2 -> {
                double equity = savings * 0.55, debt = savings * 0.35, gold = savings * 0.10;
                System.out.println("• 55% Equity MF (large + mid)   : " + formatINR(equity));
                System.out.println("• 35% Debt / Hybrid MF          : " + formatINR(debt));
                System.out.println("• 10% Gold ETF                  : " + formatINR(gold));
            }
            case 3 -> { 
                System.out.println("• 100% Nifty-50 / Sensex Index Fund SIP : " + formatINR(savings));
                System.out.println("  (Lowest cost, long-term compounding)");
            }
            case 4 -> { 
                double core = savings * 0.50, alt = savings * 0.30, stable = savings * 0.20;
                System.out.println("• 50% Bitcoin / Ethereum (core) : " + formatINR(core));
                System.out.println("• 30% High-potential altcoins   : " + formatINR(alt));
                System.out.println("• 20% Stablecoin / Cash buffer  : " + formatINR(stable));
                System.out.println("  Warning: Crypto is volatile – never invest more than you can lose.");
            }
            case 5 -> { 
                double reit = savings * 0.70, ppf = savings * 0.30;
                System.out.println("• 70% REITs / InvITs (liquid real-estate) : " + formatINR(reit));
                System.out.println("• 30% PPF / Debt for safety               : " + formatINR(ppf));
            }
            case 6 -> { 
                double eq = savings * 0.40, debt = savings * 0.30, gold = savings * 0.15, ppf = savings * 0.15;
                System.out.println("• 40% Equity (large + mid)   : " + formatINR(eq));
                System.out.println("• 30% Debt / Hybrid          : " + formatINR(debt));
                System.out.println("• 15% Gold                   : " + formatINR(gold));
                System.out.println("• 15% PPF / NPS              : " + formatINR(ppf));
            }
        }
        System.out.println("\nNext step: Open a demat/trading account, set auto-debit SIPs, and review every 6 months.");
        System.out.println("Happy investing! ");
    }
}