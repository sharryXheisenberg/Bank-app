package repository;

import domain.Account;

import java.util.*;

public class AccountRepository {
    private final Map<String , Account> accountsByNUmber= new HashMap<>();
    public void save(Account account){
        accountsByNUmber.put(account.getAccountNumber(), account);
    }
    public List<Account> findAll() {
        return new ArrayList<>(accountsByNUmber.values());
    }

    public Optional<Account> findByNumber(String accountNumber) {
        return Optional.ofNullable(accountsByNUmber.get(accountNumber));
    }
}
