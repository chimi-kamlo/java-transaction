package com.transaction.controllers;

import com.transaction.services.TransfertService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(path = "transfert")
public class TransfertController {
 private final TransfertService transfertService;

    public TransfertController(TransfertService transfertService) {
        this.transfertService = transfertService;
    }

    @PostMapping
    public String transfert(@RequestParam Long sendId  ,
                            @RequestParam Long receivId,
                            @RequestParam Double montant){

        try {
            this.transfertService.transfer(sendId,receivId,montant);
        } catch (Exception e) {
            return "le transfert a echoué: " + e.getMessage();
        }
return " transfert reussie !!";
    }
}
