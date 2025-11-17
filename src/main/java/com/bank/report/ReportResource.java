package com.bank.report;

import com.bank.report.dto.StatementDTO;
import com.bank.report.service.PdfService;
import com.bank.report.service.StatementService;
import jakarta.inject.Inject;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.Response;

@Path("/report")
public class ReportResource {

    @Inject
    StatementService statementService;

    @Inject
    PdfService pdfService;

    @GET
    @Path("/{accountId}/pdf")
    @Produces("application/pdf")
    public Response generatePdf(@PathParam("accountId") String accountId) {

        System.out.println("account in:---------------------------------------------"+accountId);
        StatementDTO st = statementService.generateStatement(accountId);
        byte[] pdf = pdfService.generatePdf(st);

        return Response.ok(pdf)
                .header("Content-Disposition", "attachment; filename=statement-" + accountId + ".pdf")
                .build();
    }
}

