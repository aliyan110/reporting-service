package com.bank.report.service;

import com.bank.report.dto.StatementDTO;
import com.bank.report.dto.TransactionDTO;
import com.lowagie.text.*;
import com.lowagie.text.pdf.PdfWriter;


import jakarta.enterprise.context.ApplicationScoped;
import java.io.ByteArrayOutputStream;
import java.time.Instant;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;

@ApplicationScoped
public class PdfService {

    public byte[] generatePdf(StatementDTO st) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss")
                .withZone(ZoneId.systemDefault());

        Document doc = new Document();
        PdfWriter.getInstance(doc, baos);

        doc.open();
        doc.add(new Paragraph("Bank Account Statement", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18)));
        doc.add(new Paragraph("Generated At: " + st.generatedAt));
        doc.add(new Paragraph(" "));

        // Account Details
        doc.add(new Paragraph("Account Holder: " + st.account.accountTitle));
        doc.add(new Paragraph("Account Number: " + st.account.accountNumber));
        doc.add(new Paragraph("Current Balance: " + st.account.balance));
        doc.add(new Paragraph(" "));
        doc.add(new Paragraph("Transaction History:", FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14)));
        doc.add(new Paragraph(" "));

        // Table for transactions
        Table table = new Table(6);
        table.setWidth(100);
        table.addCell("Date");
        table.addCell("Tran. ID");
        table.addCell("From Acc.");
        table.addCell("To Acc.");
        table.addCell("Amount");
        table.addCell("Status");

        for (TransactionDTO tx : st.transactions) {
            // Parse the string timestamp
            Instant instant = Instant.parse(tx.timestamp);
            // Format it to human-readable string
            String formattedTimestamp = formatter.format(instant);

            table.addCell(formattedTimestamp);
            table.addCell(tx.transactionId.substring(tx.transactionId.lastIndexOf('-') + 1));
            table.addCell(tx.fromAccount);
            table.addCell(tx.toAccount);
            table.addCell(String.valueOf(tx.amount));
            table.addCell(tx.status);
        }

        doc.add(table);
        doc.close();

        return baos.toByteArray();
    }
}

