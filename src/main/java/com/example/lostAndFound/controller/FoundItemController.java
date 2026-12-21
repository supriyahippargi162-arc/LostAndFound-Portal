package com.example.lostAndFound.controller;

import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.service.FoundItemService;
import jakarta.validation.Valid;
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
    public ResponseEntity<FoundItem> createFoundItem(@Valid @RequestBody FoundItem foundItemReq){
        FoundItem createdFoundItem = foundItemService.createFoundItem(foundItemReq);
        return ResponseEntity.status(HttpStatus.CREATED).body(createdFoundItem);

    }

    @GetMapping
    public List<FoundItem> getAllitem(){
        List<FoundItem> listAll = foundItemService.getAllFoundItem();
        return listAll;
    }

    @GetMapping("/{id}")
    public ResponseEntity<FoundItem> getItem(@PathVariable Long id){
        FoundItem getfoundItem = foundItemService.getItem(id);

        if(getfoundItem == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(getfoundItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoundItem> updateFoundItem(@PathVariable Long id,
                                                     @Valid @RequestBody FoundItem foundItem){
        FoundItem updatedItem = foundItemService.updateFoundItem(id, foundItem);
        if(updatedItem == null){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFoundItem(@PathVariable Long id){
        Boolean isDeleted = foundItemService.deleteFoundItem(id);
        if(isDeleted == false){
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok("Deleted");
    }
}
