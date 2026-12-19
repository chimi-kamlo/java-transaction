package com.transaction.services;

import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.concurrent.Callable;

@Slf4j
@Service
public class ThreadService2 implements Callable {

    public int print(){
        log.info("return valeur: {}" ,Thread.currentThread().getName());
        return 200;
    }

    @Override
    public Object call() throws Exception {
      return  print();

    }
}
