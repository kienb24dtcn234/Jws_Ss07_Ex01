package re.exam.controller;


import re.exam.service.TransactionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class TransactionController {

    private final TransactionService transactionService;

    public TransactionController(TransactionService transactionService) {
        this.transactionService = transactionService;
    }

    @GetMapping("/test-payment")
    public String testPayment() {
        boolean ok = transactionService.processPayment("123456789", 1000.0);
        return ok ? "OK" : "FAIL";
    }
}
