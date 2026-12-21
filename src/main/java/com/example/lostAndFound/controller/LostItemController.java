package com.example.lostAndFound.controller;

import com.example.lostAndFound.entity.LostItem;
import com.example.lostAndFound.service.LostItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/lost-items")
public class LostItemController {

    LostItemService lostItemService;
    public LostItemController(LostItemService lostItemService){
        this.lostItemService = lostItemService;
    }

    @PostMapping
    public ResponseEntity<LostItem> createLostItem(@Valid @RequestBody LostItem lostItemReq){
        LostItem createdLostItem = lostItemService.createLostItem(lostItemReq);

        return ResponseEntity.status(HttpStatus.CREATED).body(createdLostItem);
    }

    @GetMapping
    public List<LostItem> getAllLostItem(){
        List<LostItem> listLostItem = lostItemService.getAllLostItems();
        return listLostItem;

    }

    @GetMapping("/{id}")
    public ResponseEntity<LostItem> getLostItem(@PathVariable Long id){
        LostItem lostItemById = lostItemService.getLostItem(id);
        if(lostItemById == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(lostItemById);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LostItem> updateLostItem(@Valid @RequestBody LostItem lostItemReq,
                                                   @PathVariable Long id){
        LostItem updatedLostItem = lostItemService.updateLostItem(lostItemReq,id);
        if(updatedLostItem == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedLostItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLostItem(@PathVariable Long id){
        Boolean isDeleted = lostItemService.deleteLostItem(id);
        if(isDeleted == false){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Deleted");
    }
}
