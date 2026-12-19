package com.transaction.controllers;

import com.transaction.services.ThreadService1;
import com.transaction.services.ThreadService2;
import com.transaction.services.ThreadService3;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.*;

@Slf4j
@RestController
@RequestMapping(path = "threads")
public class ThreadController {
private  final ThreadService3 threadService3;
private final ThreadService1 threadService1;
private final ThreadService2 threadService2;

    public ThreadController(ThreadService3 threadService3, ThreadService1 threadService1, ThreadService2 threadService2) {
        this.threadService3 = threadService3;
        this.threadService1 = threadService1;

        this.threadService2 = threadService2;
    }

    @PostMapping
    public void threads() throws InterruptedException, ExecutionException {
       Thread t1 = new Thread(()->{
           for (int i=1 ; i<=29;i+=2){
               System.out.println(i);
               try {
                   Thread.sleep(3000);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
           }
       });
       Thread t2 = new Thread(()->{
           for (int i=2 ; i<=30;i+=2){
               System.out.println(i);
               try {
                   Thread.sleep(3000);
               } catch (InterruptedException e) {
                   throw new RuntimeException(e);
               }
           }
        });

        ExecutorService executorService = Executors.newFixedThreadPool(2);

        Future<?> future1 = executorService.submit(() -> {
            try {
                Thread.sleep(2000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            System.out.println("je suis le Thread 1:{} "+ Thread.currentThread().getName());
        });

        Future<Integer> future = executorService.submit(() -> {
            log.info("return valeur: {}", Thread.currentThread().getName());
            return 200;
        });

        System.out.println("valeur: " + future.get());
        future1.get();
        System.out.println("isDone: " + future1.isDone());

    executorService.shutdown();

        System.out.println(executorService.isShutdown());
    }
}
