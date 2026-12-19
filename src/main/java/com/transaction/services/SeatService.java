package com.transaction.services;

import com.transaction.Repository.SeatRepository;
import com.transaction.entities.Seat;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@AllArgsConstructor
public class SeatService {
    private final SeatRepository seatRepository;


    public void createSeat(Seat seat){
        this.seatRepository.save(seat);
    }
 @Transactional
    public Seat BlockedSeat(Long id){
        Seat seat = this.seatRepository.findById(id).orElseThrow(()-> new RuntimeException("Seat introuvable!"));

        System.out.println(Thread.currentThread().getName() + " charge le Saet avec la version: " + seat.getVersion());
        if (seat.isBlocked()){
            throw new RuntimeException("le Saet est deja bloquer");
        }
        seat.setBlocked(true);
       return this.seatRepository.save(seat);
    }

    @Transactional
    public Seat BlockedSeatPessimistic(Long id){
        Seat seat = this.seatRepository.findByIdAndLocked(id).orElseThrow(()-> new RuntimeException("Seat introuvable!"));

        if (seat.isBlocked()){
            throw new RuntimeException("le Saet est deja bloquer");
        }
        seat.setBlocked(true);
        return this.seatRepository.save(seat);

    }


}
