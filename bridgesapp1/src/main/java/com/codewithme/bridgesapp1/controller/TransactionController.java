package com.codewithme.bridgesapp1.controller;

import com.codewithme.bridgesapp1.model.Transaction;
import com.codewithme.bridgesapp1.service.TransactionService; // ✅ CORRECT IMPORT

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionController {

    private final TransactionService transactionService;

    // GET ALL
    @GetMapping
    public List<Transaction> getAll() {
        return transactionService.getAll(); 
    }

    // GET ONE
    @GetMapping("/{id}")
    public Transaction getById(@PathVariable Long id) {
        return transactionService.getById(id);
    }

    // CREATE
    @PostMapping
    public Transaction create(@RequestBody Transaction transaction) {
        return transactionService.save(transaction);
    }
    // ANALYZE EXISTING TRANSACTION
    @PostMapping("/{id}/analyze")
    public ResponseEntity<?> analyzeById(@PathVariable Long id) {
        return ResponseEntity.ok(transactionService.rescore(id));
    }   

    // UPDATE STATUS
    @PutMapping("/{id}/status")
    public ResponseEntity<?> updateStatus(
            @PathVariable Long id,
           @RequestParam String status) {
        Transaction t = transactionService.getById(id);
        t.setStatus(status);
        return ResponseEntity.ok(transactionService.save(t));
   }

    // DELETE
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        transactionService.delete(id);
    }
    // STATS FOR DASHBOARD
    @GetMapping("/stats")
    public ResponseEntity<?> getStats() {
        return ResponseEntity.ok(transactionService.getStats());
   }

   // FLASK HEALTH CHECK
    @GetMapping("/flask-health")
    public ResponseEntity<?> flaskHealth() {
        try {
            org.springframework.web.client.RestTemplate rest =
               new org.springframework.web.client.RestTemplate();
            return ResponseEntity.ok(
               rest.getForObject("http://localhost:5000/health", Map.class)
           );
        } catch (Exception e) {
            return ResponseEntity.ok(Map.of(
            "status", "Flask not running",
            "error", e.getMessage()
          ));
       }
   }
    // REAL-TIME ANALYSIS
    @PostMapping("/analyze")
    public ResponseEntity<?> analyzeRealTime(@RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(transactionService.scoreFormData(payload)); 
    }

    // STATS
   
}