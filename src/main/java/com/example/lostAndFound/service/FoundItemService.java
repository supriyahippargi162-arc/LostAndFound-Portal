package com.example.lostAndFound.service;

import com.example.lostAndFound.entity.FoundItem;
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
}
