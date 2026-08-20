package com.sofiamorales.demorepossitory;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

public interface AccountRepository extends JpaRepository<Account, Long> {
Optional<Account> findbyAccountNumber(String accountNumber);
list<Account> finByUserId(Long userId);
}
