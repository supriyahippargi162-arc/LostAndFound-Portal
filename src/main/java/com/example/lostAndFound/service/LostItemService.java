package com.example.lostAndFound.service;


import com.example.lostAndFound.entity.LostItem;
import com.example.lostAndFound.repository.LostItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class LostItemService {

    LostItemRepository lostItemRepository;
    public LostItemService(LostItemRepository lostItemRepository){
        this.lostItemRepository = lostItemRepository;
    }

    public LostItem createLostItem(LostItem lostItemReq){
        return lostItemRepository.save(lostItemReq);
    }

    public List<LostItem> getAllLostItems(){
        List<LostItem> serviceResp = lostItemRepository.findAll();
        return serviceResp;

    }

    public LostItem getLostItem(Long id){
        Optional<LostItem> serviceResp = lostItemRepository.findById(id);

        if(serviceResp.isPresent()){
            return serviceResp.get();
        }
        return null;
    }

    public LostItem updateLostItem(LostItem lostItemReq, Long id){
        Optional<LostItem> serviceResp = lostItemRepository.findById(id);
        if(serviceResp.isEmpty()){
            return null;
        }
        LostItem lostItemToSave = serviceResp.get();

        lostItemToSave.setCampusLocation(lostItemReq.getCampusLocation());
        lostItemToSave.setCategory(lostItemReq.getCategory());
        lostItemToSave.setDateLost(lostItemReq.getDateLost());
        lostItemToSave.setDescription(lostItemReq.getDescription());
        lostItemToSave.setTitle(lostItemReq.getTitle());
        lostItemToSave.setStatus(lostItemReq.getStatus());

        return lostItemRepository.save(lostItemToSave);
    }
    public Boolean deleteLostItem(Long id){
        Boolean serviceResp = lostItemRepository.existsById(id);

        if(!serviceResp){
            return false;
        }
        lostItemRepository.deleteById(id);

        return true;

    }
}
