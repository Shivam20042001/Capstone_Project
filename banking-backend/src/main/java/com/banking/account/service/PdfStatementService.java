package com.banking.account.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.banking.account.entity.Transaction;
import com.lowagie.text.*;
import com.lowagie.text.pdf.*;

import jakarta.servlet.http.HttpServletResponse;

@Service
public class PdfStatementService {

    public void generatePdf(
            List<Transaction> transactions,
            HttpServletResponse response) throws Exception {

        Document document = new Document(PageSize.A4);
        PdfWriter.getInstance(document, response.getOutputStream());

        document.open();

        Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 16);
        Paragraph title = new Paragraph("Account Statement", titleFont);
        title.setAlignment(Element.ALIGN_CENTER);
        document.add(title);

        document.add(new Paragraph(" "));
        document.add(new Paragraph("Transactions:"));
        document.add(new Paragraph(" "));

        PdfPTable table = new PdfPTable(5);
        table.setWidthPercentage(100);

        table.addCell("ID");
        table.addCell("Amount");
        table.addCell("Type");
        table.addCell("Date");
        table.addCell("Description");

        for (Transaction t : transactions) {
            table.addCell(String.valueOf(t.getId()));
            table.addCell(String.valueOf(t.getAmount()));
            table.addCell(t.getType());
            table.addCell(String.valueOf(t.getTransactionDate()));
            table.addCell(t.getDescription());
        }

        document.add(table);
        document.close();
    }
}
