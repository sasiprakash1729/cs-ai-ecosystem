package com.infosys.transactionRiskScorer;

public final class RiskWorkflowHelper {

    public final RiskWorkflowType getRiskWorkflowType(Integer riskScore) {
        if (riskScore < 40) {
            return RiskWorkflowType.APPROVED;
        }
        else if (riskScore < 80) {
            return RiskWorkflowType.REVIEW;
        }
        else {
            return RiskWorkflowType.DECLINED;
        }
    }
}
