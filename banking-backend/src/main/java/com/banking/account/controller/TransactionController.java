package com.banking.account.controller;

import java.io.PrintWriter;
import java.util.List;
import com.banking.account.service.PdfStatementService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.servlet.http.HttpServletResponse;

import com.banking.account.entity.Transaction;
import com.banking.account.service.TransactionService;
import com.banking.notification.service.NotificationService;

@RestController
@RequestMapping("/api/transactions")
public class TransactionController {
	@Autowired
	private PdfStatementService pdfStatementService;

    @Autowired
    private TransactionService transactionService;

    @Autowired
    private NotificationService notificationService;

    @GetMapping("/download/{userId}")
    public void downloadCsv(
            @PathVariable Long userId,
            HttpServletResponse response) throws Exception {

        response.setContentType("text/csv");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=transactions.csv");

        List<Transaction> transactions =
                transactionService.getTransactions(userId);

        PrintWriter writer = response.getWriter();
        writer.println("ID,Amount,Type,Date,Description");

        for (Transaction t : transactions) {
            writer.println(
                t.getId() + "," +
                t.getAmount() + "," +
                t.getType() + "," +
                t.getTransactionDate() + "," +
                t.getDescription()
            );
        }

        writer.flush();

        // create notification
        notificationService.createNotification(
                userId,
                "Transaction history downloaded (CSV)"
        );
    }
    @GetMapping("/statement/pdf/{userId}")
    public void downloadPdf(
            @PathVariable Long userId,
            HttpServletResponse response) throws Exception {

        response.setContentType("application/pdf");
        response.setHeader(
                "Content-Disposition",
                "attachment; filename=account_statement.pdf");

        List<Transaction> transactions =
                transactionService.getTransactions(userId);

        pdfStatementService.generatePdf(transactions, response);

        notificationService.createNotification(
                userId,
                "Account statement downloaded (PDF)"
        );
    }

}
