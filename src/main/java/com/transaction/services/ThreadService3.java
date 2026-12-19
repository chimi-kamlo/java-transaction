package com.transaction.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
@Slf4j
@Service
public class ThreadService3 implements Runnable {
  public   int counter =0;

    public void print(){
        log.info("je suis le Thread 3: " + Thread.currentThread().getName());
    }

  public    void inCrement(){
        counter++;
    }
    @Override
    public void run() {
        print();

    }
}
