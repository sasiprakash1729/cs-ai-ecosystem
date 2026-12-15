package com.infosys.transactionRiskScorer;

public interface ITransactionRiskService {
    RiskWorkflowType computeRisk(Transaction transaction);
}
