package com.example.lostAndFound.controller;

import com.example.lostAndFound.entity.LostItem;
import com.example.lostAndFound.security.CustomUserDetails;
import com.example.lostAndFound.service.LostItemService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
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
    public ResponseEntity<LostItem> createLostItem(@Valid @RequestBody LostItem lostItemReq,
                                                   @AuthenticationPrincipal CustomUserDetails customUserDetails){
        LostItem createdLostItem = lostItemService.createLostItem(lostItemReq,customUserDetails.getUsername());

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

        return ResponseEntity.ok(lostItemById);
    }

    @PutMapping("/{id}")
    public ResponseEntity<LostItem> updateLostItem(@Valid @RequestBody LostItem lostItemReq,
                                                   @PathVariable Long id,
                                                   @AuthenticationPrincipal CustomUserDetails customUserDetails){
        LostItem updatedLostItem = lostItemService.updateLostItem(lostItemReq,id,customUserDetails.getUsername());

        return ResponseEntity.ok(updatedLostItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteLostItem(@PathVariable Long id,
                                                 @AuthenticationPrincipal CustomUserDetails customUserDetails){
        lostItemService.deleteLostItem(id,customUserDetails.getUsername());

        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/search")
    public List<LostItem> searchLostItem(@RequestParam(required = false) String keyword,
                                         @RequestParam(required = false) String location,
                                         @RequestParam(required = false) String category){
        List<LostItem> searchResult = lostItemService.searchLostItem(keyword, location, category);
        return searchResult;
    }
}
