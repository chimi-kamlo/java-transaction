package com.transaction.controllers;

import com.transaction.entities.Seat;
import com.transaction.services.OptimisticTestService;
import com.transaction.services.PessimisticService;
import com.transaction.services.SeatService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "seats")
@AllArgsConstructor
public class SeatController {
    private final SeatService seatService;
    private  final OptimisticTestService optimisticTestService;
    private final PessimisticService pessimisticService;

    @PostMapping
    public ResponseEntity<String> createSeat( @RequestBody Seat seat){
            this.seatService.createSeat(seat);
       return ResponseEntity.ok("succes");
    }

    @PatchMapping(path = "/{id}")
    public String optimisticTest(@PathVariable Long id) throws InterruptedException {
        this.optimisticTestService.optimisticTest(id);
      return  " debut regardez les logs";
    }
    @PutMapping(path = "/{id}")
    public String pessimisticTest(@PathVariable Long id) throws InterruptedException {
        this.pessimisticService.pessimisticTest(id);
        return  " debut regardez les logs";
    }
}
