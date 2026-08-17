package com.finantic.finantic.api;

import com.finantic.finantic.entry.TransactionEntry;
import com.finantic.finantic.entry.TransactionRepository;

import lombok.RequiredArgsConstructor;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
public class TransactionApiController {

    private final TransactionRepository repository;


    @GetMapping
    public List<TransactionEntry> getAll() {

        return repository.findAll();
    }


    @GetMapping("/{id}")
    public TransactionEntry getOne(
            @PathVariable Long id
    ) {

        return repository.findById(id)
                .orElseThrow();
    }


    @PostMapping
    public TransactionEntry create(
            @RequestBody TransactionEntry entry
    ) {

        return repository.save(entry);
    }


    @DeleteMapping("/{id}")
    public void delete(
            @PathVariable Long id
    ) {

        repository.deleteById(id);
    }
}