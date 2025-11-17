package com.bank.report.service;


import com.bank.report.client.AccountClient;
import com.bank.report.client.TransactionClient;
import com.bank.report.dto.AccountDTO;
import com.bank.report.dto.StatementDTO;
import com.bank.report.dto.TransactionDTO;
import jakarta.enterprise.context.ApplicationScoped;
import org.eclipse.microprofile.rest.client.inject.RestClient;

import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.List;

@ApplicationScoped
public class StatementService {

    @RestClient
    AccountClient accountsClient;

    @RestClient
    TransactionClient transactionsClient;

    public StatementDTO generateStatement(String accountId) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
                .withZone(ZoneId.systemDefault());

        AccountDTO account = accountsClient.getAccount(accountId);
        List<TransactionDTO> transactions = transactionsClient.getTransactionsForAccount(accountId);

        StatementDTO st = new StatementDTO();
        st.account = account;
        st.transactions = transactions;
        st.generatedAt = formatter.format(Instant.now());

        return st;
    }
}

