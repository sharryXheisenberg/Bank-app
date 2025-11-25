package repository;

import domain.Account;
import domain.Customer;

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

    public List<Account> findByCustomerID(String customerId) {
        List<Account> result = new ArrayList<>();
        for(Account c: accountsByNUmber.values()){
            if(c.getCustomerId().equals(customerId))
                result.add(c);
        }
        return List.of();
    }
}
