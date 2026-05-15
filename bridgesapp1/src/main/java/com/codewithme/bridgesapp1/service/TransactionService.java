package com.codewithme.bridgesapp1.service;

import com.codewithme.bridgesapp1.model.FraudResult;
import com.codewithme.bridgesapp1.model.Transaction;

import java.util.List;
import java.util.Map;

public interface TransactionService {

    List<Transaction> getAll();

    Transaction getById(Long id);

    Transaction save(Transaction t);

    void delete(Long id);

    Transaction rescore(Long id);

    FraudResult scoreFormData(Map<String, Object> data);

    Map<String, Object> getStats();
}