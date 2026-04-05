package financeapp.demo.controller;

import financeapp.demo.entity.FinancialRecord;
import financeapp.demo.service.FinancialRecordService;
import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/records")
public class FinancialRecordController {

    private final FinancialRecordService service;

    public FinancialRecordController(FinancialRecordService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<FinancialRecord> create(@Valid @RequestBody FinancialRecord record) {
        FinancialRecord created = service.create(record);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<FinancialRecord>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<FinancialRecord> update(@PathVariable Long id,
                                                  @Valid @RequestBody FinancialRecord record) {
        return ResponseEntity.ok(service.update(id, record));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filter")
    public ResponseEntity<List<FinancialRecord>> filter(
            @RequestParam(required = false) String type,
            @RequestParam(required = false) String category) {

        List<FinancialRecord> result = service.getAll().stream()
                .filter(r -> type == null || r.getType().equalsIgnoreCase(type))
                .filter(r -> category == null || r.getCategory().equalsIgnoreCase(category))
                .toList();

        return ResponseEntity.ok(result);
    }
}