package com.bank.report.client;

import com.bank.report.dto.TransactionDTO;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.*;
import java.util.List;

@Path("/internal/accounts")
@RegisterRestClient
public interface TransactionClient {

    @GET
    @Path("/{id}/transactions")
    List<TransactionDTO> getTransactionsForAccount(@PathParam("id") String id);
}

