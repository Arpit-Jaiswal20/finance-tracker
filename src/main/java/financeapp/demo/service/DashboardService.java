package financeapp.demo.service;

import financeapp.demo.entity.FinancialRecord;
import financeapp.demo.repository.FinancialRecordRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@Service
public class DashboardService {

    private final FinancialRecordRepository repo;

    public DashboardService(FinancialRecordRepository repo) {
        this.repo = repo;
    }

    public double totalIncome() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equals("INCOME"))
                .mapToDouble(r -> r.getAmount())
                .sum();
    }

    public double totalExpense() {
        return repo.findAll().stream()
                .filter(r -> r.getType().equals("EXPENSE"))
                .mapToDouble(r -> r.getAmount())
                .sum();
    }

    public Map<String, Double> categoryTotals() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(
                        FinancialRecord::getCategory,
                        Collectors.summingDouble(FinancialRecord::getAmount)
                ));
    }

    public List<FinancialRecord> recentActivity() {
        return repo.findAll().stream()
                .sorted((a, b) -> b.getDate().compareTo(a.getDate()))
                .limit(5)
                .toList();
    }

    public Map<Integer, Double> monthlyTrends() {
        return repo.findAll().stream()
                .collect(Collectors.groupingBy(
                        r -> r.getDate().getMonthValue(),
                        Collectors.summingDouble(FinancialRecord::getAmount)
                ));
    }
}
