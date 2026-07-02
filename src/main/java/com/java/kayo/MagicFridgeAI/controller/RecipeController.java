package com.java.kayo.MagicFridgeAI.controller;

import com.java.kayo.MagicFridgeAI.FoodDTO.FoodDTO;
import com.java.kayo.MagicFridgeAI.model.FoodItem;
import com.java.kayo.MagicFridgeAI.service.ChatGptService;
import com.java.kayo.MagicFridgeAI.service.FoodItemService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Mono;

import java.util.List;

@RestController
public class RecipeController {

    private FoodItemService foodItemService;
private ChatGptService chatGptService;

    public RecipeController(FoodItemService foodItemService, ChatGptService chatGptService) {
        this.foodItemService = foodItemService;
        this.chatGptService = chatGptService;
    }

    @GetMapping("/generate")
    public Mono<ResponseEntity<String>> generatRecipe(){
        List<FoodDTO> fooditens = foodItemService.Listar();
        return chatGptService.generateRecipe(fooditens)
                .map(recipe -> ResponseEntity.ok(recipe))
                .defaultIfEmpty(ResponseEntity.noContent().build());

    }
}
