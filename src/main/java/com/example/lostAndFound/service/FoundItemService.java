package com.example.lostAndFound.service;

import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.exception.ItemNotFoundException;
import com.example.lostAndFound.repository.FoundItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
public class FoundItemService {

    FoundItemRepository foundItemRepository;

    public FoundItemService(FoundItemRepository foundItemRepository){
        this.foundItemRepository = foundItemRepository;
    }

    public FoundItem createFoundItem(FoundItem foundItemReq){
        return foundItemRepository.save(foundItemReq);
    }

    public List<FoundItem> getAllFoundItem(){
        List<FoundItem> serviceResp = foundItemRepository.findAll();
        return serviceResp;
    }

    public FoundItem getItem(Long id){
        FoundItem serviceResp = foundItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("FoundItem with id "+id+" not found"));

        return serviceResp;
    }

    public FoundItem updateFoundItem(Long id,FoundItem foundItemReq){
        FoundItem existingItem = foundItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("FoundItem with id "+id+" not found"));




        existingItem.setCampusLocation(foundItemReq.getCampusLocation());
        existingItem.setCategory(foundItemReq.getCategory());
        existingItem.setDateFound(foundItemReq.getDateFound());
        existingItem.setDescription(foundItemReq.getDescription());
        existingItem.setStatus(foundItemReq.getStatus());
        existingItem.setTitle(foundItemReq.getTitle());

        return foundItemRepository.save(existingItem);
    }

    public void deleteFoundItem(Long id){
        FoundItem deleted = foundItemRepository.findById(id).
                orElseThrow(()-> new ItemNotFoundException("FoundItem with id "+id+" not found"));


        foundItemRepository.delete(deleted);

    }
}
