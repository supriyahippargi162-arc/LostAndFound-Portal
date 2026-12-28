package com.example.lostAndFound.controller;

import com.example.lostAndFound.entity.FoundItem;
import com.example.lostAndFound.repository.UserRepository;
import com.example.lostAndFound.security.CustomUserDetails;
import com.example.lostAndFound.service.FoundItemService;
import jakarta.validation.Valid;
import org.springframework.boot.jpa.autoconfigure.EntityManagerFactoryBuilderCustomizer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.DuplicateFormatFlagsException;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/v1/found-items")
public class FoundItemController {



    FoundItemService foundItemService;

    public FoundItemController(FoundItemService foundItemService ){
        this.foundItemService = foundItemService;


    }

    @PostMapping
    public ResponseEntity<FoundItem> createFoundItem(@Valid @RequestBody FoundItem foundItemReq,
                                                     @AuthenticationPrincipal CustomUserDetails customUserDetails){

        FoundItem createdFoundItem = foundItemService.createFoundItem(foundItemReq,customUserDetails.getUsername());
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


        return ResponseEntity.ok(getfoundItem);
    }

    @PutMapping("/{id}")
    public ResponseEntity<FoundItem> updateFoundItem(@PathVariable Long id,
                                                     @Valid @RequestBody FoundItem foundItem,
                                                     @AuthenticationPrincipal CustomUserDetails customUserDetails){
        FoundItem updatedItem = foundItemService.updateFoundItem(id, foundItem,customUserDetails.getUsername());

        return ResponseEntity.ok(updatedItem);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteFoundItem(@PathVariable Long id,
                                                  @AuthenticationPrincipal CustomUserDetails customUserDetails){
        foundItemService.deleteFoundItem(id,customUserDetails.getUsername());

        return ResponseEntity.ok("Deleted");
    }

    @GetMapping("/search")
    public List<FoundItem> searchFoundItem(@RequestParam(required = false) String keyword,
                                           @RequestParam(required = false) String location,
                                           @RequestParam(required = false)String category){
        List<FoundItem> searchResults = foundItemService.searchFoundItems(keyword,location,category);
        return searchResults;
    }
}
