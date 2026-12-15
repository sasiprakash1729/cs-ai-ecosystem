package com.infosys.transactionRiskScorer;

public interface RiskRule {
    Integer computeRiskScore(Transaction transaction);
}
