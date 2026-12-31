package com.aryan.banking.controller;

import com.aryan.banking.dto.CardRequest;
import com.aryan.banking.model.Card;
import com.aryan.banking.service.BankingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cards")
public class CardController {

    private final BankingService bankingService;

    public CardController(BankingService bankingService) {
        this.bankingService = bankingService;
    }

    @GetMapping
    public List<Card> getAll() {
        return bankingService.getAllCards();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Card create(@Valid @RequestBody CardRequest request) {
        return bankingService.createCard(request);
    }

    @PatchMapping("/{id}/freeze")
    public Card toggleFreeze(@PathVariable Long id) {
        return bankingService.toggleFreeze(id);
    }
}
