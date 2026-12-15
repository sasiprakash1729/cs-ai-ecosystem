package com.infosys.transactionRiskScorer;

import java.time.Duration;
import java.time.Instant;
import java.util.*;

public class TransactionThresholdRule implements RiskRule {

    private Map<Integer, Deque<Transaction>> recentTransactions = new HashMap<>();


    private void holdLastTenMinutesTransactions(Transaction transaction) {
        Deque<Transaction> recentTransactionOfTheUser = recentTransactions.computeIfAbsent(transaction.userId(), (userid) -> new ArrayDeque<>());

        Instant tenMinutesAgo = Instant.now().minus(Duration.ofMinutes(10));
        while (!recentTransactionOfTheUser.isEmpty() && recentTransactionOfTheUser.peekFirst().timestamps().isBefore(tenMinutesAgo)) {
            recentTransactionOfTheUser.pollFirst();
        }
        recentTransactionOfTheUser.addLast(transaction);
    }

    @Override
    public Integer computeRiskScore(Transaction transaction) {
        holdLastTenMinutesTransactions(transaction);
        Deque<Transaction> recentTransactionOfTheUser = recentTransactions.get(transaction.userId());
        if (recentTransactionOfTheUser.size() > 3) {
            return 40;
        }
        return 0;
    }
}
