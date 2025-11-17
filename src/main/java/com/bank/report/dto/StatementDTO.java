package com.bank.report.dto;

import java.util.List;

public class StatementDTO {
    public AccountDTO account;
    public List<TransactionDTO> transactions;
    public String generatedAt;
}

