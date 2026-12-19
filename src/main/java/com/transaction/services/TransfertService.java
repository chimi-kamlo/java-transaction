package com.transaction.services;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class TransfertService {
    private final UserService userService;

    public TransfertService(UserService userService) {
        this.userService = userService;
    }
   @Transactional
    public void transfer(Long sendId  ,Long receivId, Double montant){
        this.userService.debit(sendId,montant);
        this.userService.credit(receivId,montant);
    }
}
