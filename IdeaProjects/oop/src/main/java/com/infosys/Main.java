package com.infosys;

import com.infosys.transactionRiskScorer.*;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

public class Main {

    public static int add(int a, int b) {
        return a + b;
    }

    public static double add(int a, double v) {
        return a + v;
    }

    public static void main(String[] args) {
        List<Transaction> transactions = new ArrayList<>();

        Transaction transaction1 = new Transaction(1, 12, 5000.0, "Rupee", "INDIA", Instant.now());
        Transaction transaction2 = new Transaction(2, 2, 4000.0, "Dollar", "USA", Instant.now());
        Transaction transaction3 = new Transaction(3, 12, 3000.0, "Rupee", "INDIA", Instant.now().plus(3, ChronoUnit.MINUTES));
        Transaction transaction4 = new Transaction(4, 2, 3000.0, "Dollar", "USA", Instant.now().plus(4, ChronoUnit.MINUTES));
        Transaction transaction5 = new Transaction(5, 12, 3000.0, "Rupee", "INDIA", Instant.now().plus(7, ChronoUnit.MINUTES));
        Transaction transaction6 = new Transaction(6, 12, 3000.0, "Rupee", "INDIA", Instant.now().plus(9, ChronoUnit.MINUTES));
        Transaction transaction7 = new Transaction(7, 5, 10001.0, "Dollar", "USA", Instant.now());
        Transaction transaction8 = new Transaction(8, 12, 3000.0, "Rupee", "INDIA", Instant.now().plus(14, ChronoUnit.MINUTES));
        Transaction transaction9 = new Transaction(9, 2, 10001.0, "Rupee", "INDIA", Instant.now().plus(8, ChronoUnit.MINUTES));
        Transaction transaction10 = new Transaction(10, 7, 9999.0, "Rupee", "INDIA", Instant.now());


        transactions.add(transaction1);
        transactions.add(transaction2);
        transactions.add(transaction3);
        transactions.add(transaction4);
        transactions.add(transaction5);
        transactions.add(transaction6);
        transactions.add(transaction7);
        transactions.add(transaction8);
        transactions.add(transaction9);
        transactions.add(transaction10);

        List<RiskRule> riskRules = new ArrayList<>();
        Set<String> highRiskCounties = new HashSet<>();

        highRiskCounties.add("DUBAI");
        highRiskCounties.add("USA");
        highRiskCounties.add("PAKISTAN");

        riskRules.add(new HighAmountBasedRiskRule());
        riskRules.add(new TransactionThresholdRule());
        riskRules.add(new HighRiskCountry(highRiskCounties));

        TransactionRiskService transactionRiskService = new TransactionRiskService(new RiskWorkflowHelper(), riskRules);

        for (Transaction transaction : transactions) {
            System.out.println(transactionRiskService.computeRisk(transaction));
        }

    }
}