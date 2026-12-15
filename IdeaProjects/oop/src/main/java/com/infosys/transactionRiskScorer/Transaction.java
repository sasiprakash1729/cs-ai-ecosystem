package com.infosys.transactionRiskScorer;

import java.time.Instant;

public record Transaction (Integer id, Integer userId, Double amount,
                           String currency, String country, Instant timestamps) {}
