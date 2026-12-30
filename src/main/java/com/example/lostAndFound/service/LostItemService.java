package com.example.lostAndFound.service;


import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.entity.LostItem;
import com.example.lostAndFound.entity.User;
import com.example.lostAndFound.exception.AccessDeniedException;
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

    public LostItem updateLostItem(LostItem lostItemReq, Long id, String email){
        LostItem existingItem = lostItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("LostItem with id "+id+" not found"));

        String ownerEmail = existingItem.getUser().getEmail();
        if(!(email.equals(ownerEmail))){
            throw new AccessDeniedException("Only owner can update the lost item");
        }

        existingItem.setCampusLocation(lostItemReq.getCampusLocation());
        existingItem.setCategory(lostItemReq.getCategory());
        existingItem.setDateLost(lostItemReq.getDateLost());
        existingItem.setDescription(lostItemReq.getDescription());
        existingItem.setTitle(lostItemReq.getTitle());
        existingItem.setStatus(lostItemReq.getStatus());

        return lostItemRepository.save(existingItem);
    }
    public void deleteLostItem(Long id, String email){
        LostItem serviceResp = lostItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("LostItem with id "+id+" not found"));

        String ownerEmail = serviceResp.getUser().getEmail();

        if(email.equals(ownerEmail)){
            lostItemRepository.delete(serviceResp);
        }
        else{
            throw new AccessDeniedException("Only owner can delete the lost items");
        }
    }

    public List<LostItem> searchLostItem(String keyword, String location,String category){
        String cleanKeyword = blankToNull(keyword);
        String cleanLocation = blankToNull(location);
        String cleanCategory = blankToNull(category);
        List<LostItem> seachResp = lostItemRepository.searchLostItem(cleanKeyword,cleanLocation,cleanCategory);
        return  seachResp;
    }

    private String blankToNull(String value){
        return ((value == null )|| value.isBlank()?null:value.trim());
    }
}
