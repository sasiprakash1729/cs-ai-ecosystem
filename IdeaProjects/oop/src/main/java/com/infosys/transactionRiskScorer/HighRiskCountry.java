package com.infosys.transactionRiskScorer;

import java.util.Set;

public class HighRiskCountry implements RiskRule {

    private final Set<String> highRiskCounties;

    public HighRiskCountry(Set<String> highRiskCounties) {
        this.highRiskCounties = highRiskCounties;
    }


    @Override
    public Integer computeRiskScore(Transaction transaction) {
        if (highRiskCounties.contains(transaction.country())) {
            return 30;
        }
        return 0;
    }
}
