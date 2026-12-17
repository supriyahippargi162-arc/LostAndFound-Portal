package com.example.lostAndFound.controller;

import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.service.FoundItemService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/found-items")
public class FoundItemController {

    FoundItemService foundItemService;

    public FoundItemController(FoundItemService foundItemService){
        this.foundItemService = foundItemService;
    }

    @PostMapping
    public ResponseEntity<FoundItem> createFoundItem(@RequestBody FoundItem foundItemReq){
        FoundItem createdFoundItem = foundItemService.createFoundItem(foundItemReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFoundItem);

    }

    @GetMapping
    public List<FoundItem> getAllitem(){
        List<FoundItem> listAll = foundItemService.getAllFoundItem();
        return listAll;
    }
}
