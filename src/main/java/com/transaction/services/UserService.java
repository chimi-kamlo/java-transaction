package com.transaction.services;

import com.transaction.Repository.UserRepository;
import com.transaction.entities.UserEntity;
import jakarta.persistence.EntityNotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Slf4j
@Service
public class UserService {
   private  final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
   @Transactional(propagation = Propagation.REQUIRED)
    public void debit(Long userId, Double montant){
        UserEntity user = this.userRepository.findById(userId).orElseThrow(()->new EntityNotFoundException("utilisateur introuvable"));
              log.info(user.getSolde() + " " +user.getNom());
               user.setSolde(user.getSolde()-montant);
               this.userRepository.save(user);
    }
    @Transactional(propagation = Propagation.REQUIRED)
    public void credit(Long userId, Double montant){
        UserEntity user = this.userRepository.findById(userId).orElseThrow(()->new EntityNotFoundException("utilisateur introuvable"));
        user.setSolde(user.getSolde()+montant);
        this.userRepository.save(user);
    }

    public void create(UserEntity user){
        this.userRepository.save(user);
    }

    public List<UserEntity> getAllUser(){
        return this.userRepository.findAll();
    }
}
