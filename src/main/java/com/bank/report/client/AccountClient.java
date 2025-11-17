package com.bank.report.client;

import com.bank.report.dto.AccountDTO;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;

@Path("/accounts")
@RegisterRestClient
public interface AccountClient {

    @GET
    @Path("/{id}")
    AccountDTO getAccount(@PathParam("id") String id);
}

