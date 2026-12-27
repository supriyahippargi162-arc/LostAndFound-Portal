package com.example.lostAndFound.service;


import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.entity.LostItem;
import com.example.lostAndFound.entity.User;
import com.example.lostAndFound.exception.ItemNotFoundException;
import com.example.lostAndFound.exception.UserNotFoundException;
import com.example.lostAndFound.repository.LostItemRepository;
import com.example.lostAndFound.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LostItemService {

    private final UserRepository userRepository;
    LostItemRepository lostItemRepository;
    public LostItemService(LostItemRepository lostItemRepository, UserRepository userRepository){
        this.lostItemRepository = lostItemRepository;
        this.userRepository = userRepository;
    }

    public LostItem createLostItem(LostItem lostItemReq, String email){
        User user = userRepository.findByEmail(email).orElseThrow(()-> new UserNotFoundException(email + " not found"));
        lostItemReq.setUser(user);
        return lostItemRepository.save(lostItemReq);
    }

    public List<LostItem> getAllLostItems(){
        List<LostItem> serviceResp = lostItemRepository.findAll();
        return serviceResp;

    }

    public LostItem getLostItem(Long id){
        LostItem serviceResp = lostItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("LostItem with id "+id+" not found"));
        return serviceResp;
    }

    public LostItem updateLostItem(LostItem lostItemReq, Long id){
        LostItem existingItem = lostItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("LostItem with id "+id+" not found"));

        existingItem.setCampusLocation(lostItemReq.getCampusLocation());
        existingItem.setCategory(lostItemReq.getCategory());
        existingItem.setDateLost(lostItemReq.getDateLost());
        existingItem.setDescription(lostItemReq.getDescription());
        existingItem.setTitle(lostItemReq.getTitle());
        existingItem.setStatus(lostItemReq.getStatus());

        return lostItemRepository.save(existingItem);
    }
    public void deleteLostItem(Long id){
        LostItem serviceResp = lostItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("LostItem with id "+id+" not found"));

        lostItemRepository.delete(serviceResp);



    }
}
