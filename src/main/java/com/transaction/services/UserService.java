package com.transaction.services;

import com.transaction.Repository.UserRepository;
import com.transaction.entities.UserEntity;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.stereotype.Service;

@Service
public class UserService {
   private  final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void debit(Long userId, Double montant){
        UserEntity user = this.userRepository.findById(userId).orElseThrow(()->new EntityNotFoundException("utilisateur introuvable"));
               user.setSolde(user.getSolde()-montant);
               this.userRepository.save(user);
    }

    public void credit(Long userId, Double montant){
        UserEntity user = this.userRepository.findById(userId).orElseThrow(()->new EntityNotFoundException("utilisateur introuvable"));
        user.setSolde(user.getSolde()+montant);
        this.userRepository.save(user);
    }

    public void create(UserEntity user){
        this.userRepository.save(user);
    }
}
