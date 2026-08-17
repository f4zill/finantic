package com.finantic.finantic.entry;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TransactionRepository extends JpaRepository<TransactionEntry, Long> {
}
