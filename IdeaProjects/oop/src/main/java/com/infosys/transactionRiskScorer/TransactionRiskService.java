package com.infosys.transactionRiskScorer;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class TransactionRiskService implements ITransactionRiskService {




    private final RiskWorkflowHelper riskWorkflowHelper;
    private final List<RiskRule> riskRules;


    public TransactionRiskService(RiskWorkflowHelper riskWorkflowHelper, List<RiskRule> riskRules) {
        this.riskWorkflowHelper = riskWorkflowHelper;
        this.riskRules = riskRules;
    }

    @Override
    public RiskWorkflowType computeRisk(Transaction transaction) {
        // compute risk score
        Integer riskScore = 0;
        for (RiskRule riskRule : riskRules) {
            riskScore += riskRule.computeRiskScore(transaction);
        }
        return riskWorkflowHelper.getRiskWorkflowType(riskScore);
        // decide workflow type
    }
}
