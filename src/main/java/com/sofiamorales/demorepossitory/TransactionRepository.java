package com.sofiamorales.demorepossitory;

import java.util.List;

import org.hibernate.Transaction;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.Param;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {
@Query("SELECT t FROM Transaction t WHERE t.sourceAccount.id= :accountId OR t.destinationAccount.id=accountId ORDE BY t.timestap DESC");
List<Transaction> findAllByAccountId(@Param("accountId")Long accountId);
}
