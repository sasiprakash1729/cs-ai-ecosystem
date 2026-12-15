package com.infosys.transactionRiskScorer;

public class HighAmountBasedRiskRule implements RiskRule {

    @Override
    public Integer computeRiskScore(Transaction transaction) {
        if (transaction.amount() > 10000) {
            return 50;
        }
        return 0;
    }
}
