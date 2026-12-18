package com.example.lostAndFound.service;

import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.repository.FoundItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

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
        Optional<FoundItem> serviceResp = foundItemRepository.findById(id);
        if(serviceResp.isPresent()){
            return serviceResp.get();
        }
        return null;
    }

    public FoundItem updateFoundItem(Long id,FoundItem foundItemReq){
        Optional<FoundItem> serviceResp = foundItemRepository.findById(id);

        if(serviceResp.isEmpty()){
            return null;
        }
        FoundItem itemToSave = serviceResp.get();

        itemToSave.setCampusLocation(foundItemReq.getCampusLocation());
        itemToSave.setCategory(foundItemReq.getCategory());
        itemToSave.setDateFound(foundItemReq.getDateFound());
        itemToSave.setDescription(foundItemReq.getDescription());
        itemToSave.setStatus(foundItemReq.getStatus());
        itemToSave.setTitle(foundItemReq.getTitle());

        return foundItemRepository.save(itemToSave);
    }

    public Boolean deleteFoundItem(Long id){
        Boolean deleted = foundItemRepository.existsById(id);

        if(!deleted){
            return false;
        }

        foundItemRepository.deleteById(id);
        return true;
    }
}
