package financeapp.demo.controller;

import financeapp.demo.entity.FinancialRecord;
import financeapp.demo.service.DashboardService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

    private final DashboardService service;

    public DashboardController(DashboardService service) {
        this.service = service;
    }

    @GetMapping("/summary")
    public ResponseEntity<Map<String, Double>> summary() {
        double income = service.totalIncome();
        double expense = service.totalExpense();

        Map<String, Double> result = Map.of(
                "income", income,
                "expense", expense,
                "balance", income - expense
        );

        return ResponseEntity.ok(result);
    }

    @GetMapping("/category")
    public ResponseEntity<Map<String, Double>> categoryTotals() {
        return ResponseEntity.ok(service.categoryTotals());
    }

    @GetMapping("/recent")
    public ResponseEntity<List<FinancialRecord>> recent() {
        return ResponseEntity.ok(service.recentActivity());
    }

    @GetMapping("/monthly")
    public ResponseEntity<Map<Integer, Double>> monthly() {
        return ResponseEntity.ok(service.monthlyTrends());
    }
}