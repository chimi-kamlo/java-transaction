package com.transaction.services;

import com.transaction.entities.Seat;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class OptimisticTestService {
    private final SeatService seatService;

    public void optimisticTest(Long id) throws InterruptedException {
        Thread th1 = new Thread(()->{
            try {
                System.out.println(Thread.currentThread().getName() + " envissage modifier le Seat");
                Seat seat = this.seatService.BlockedSeat(id);
                System.out.println(Thread.currentThread().getName() + " a modifier le Seat avec succes : " + seat.getVersion());
            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName() + " echouer : " + e.getMessage());

            }
        });

        Thread th2 = new Thread(()->{
            try {
                System.out.println(Thread.currentThread().getName() + " envissage modifier le Seat");
                Seat seat = this.seatService.BlockedSeat(id);
                System.out.println(Thread.currentThread().getName() + " a modifier le Seat avec succes : " + seat.getVersion());
            } catch (Exception e) {
                System.out.println(Thread.currentThread().getName() + " echouer : " + e.getMessage());

            }

        });
        th1.start();
        th2.start();
      th1.join();
      th2.join();

    }
}
