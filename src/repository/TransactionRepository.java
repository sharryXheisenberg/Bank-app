package repository;

import domain.Transaction;

import java.util.*;


public class TransactionRepository {
    private final Map<String, List<Transaction>> txByaccount = new HashMap<>();

    public void add(Transaction transaction) {
        List<Transaction> list = txByaccount.computeIfAbsent(transaction.getAccountNumber(),
                k-> new ArrayList<>());
        list.add(transaction);
    }

    public List<Transaction> findByAccount(String account) {
        return new ArrayList<>(txByaccount.getOrDefault(account,Collections.emptyList()));
    }
}
