package com.java.kayo.MagicFridgeAI.controller;

import com.java.kayo.MagicFridgeAI.FoodDTO.FoodDTO;
import com.java.kayo.MagicFridgeAI.model.FoodItem;
import com.java.kayo.MagicFridgeAI.repository.FoodItemRepository;
import com.java.kayo.MagicFridgeAI.service.FoodItemService;
import org.apache.coyote.Response;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/food")
public class FoodItemController {

    private FoodItemService foodItemService;

    public FoodItemController(FoodItemService foodItemService) {
        this.foodItemService = foodItemService;
    }


//    GET

    @GetMapping("/listar")
    public ResponseEntity<List<FoodDTO>> listar(){
        List<FoodDTO> food = foodItemService.Listar();
        return ResponseEntity.ok(food);

    }

    @GetMapping("/listar/{id}")
    public ResponseEntity<?> listarPorId(@PathVariable Long id){
        if (id != null){
            FoodDTO food = foodItemService.ListarPorId(id);
            return ResponseEntity.ok(food);
        }
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Food with id: " + id + " not found");


    }



//    POST
@PostMapping("/criar")
    public ResponseEntity<?> criar(@RequestBody FoodDTO foodItem){
        FoodDTO newFood = foodItemService.criar(foodItem);
    return ResponseEntity.status(HttpStatus.CREATED).body("Food Created Successfully! " + "Name: " + newFood.getNome() + " id: " + newFood.getId());
}


//    UPDATE

@PutMapping("/atualizar/{id}")
public ResponseEntity<?> atualizar (@PathVariable Long id, @RequestBody FoodDTO foodItem){
if(id != null){
    FoodDTO food = foodItemService.atualizar(id, foodItem);
    food.setId(id);
    return ResponseEntity.ok(food);
}
return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Food with id: " + id + " not found");

}


//    DELETE

@DeleteMapping("/delete/{id}")
    public ResponseEntity<String> deletar(@PathVariable Long id){

        if(foodItemService.ListarPorId(id) != null){
            foodItemService.deletar(id);
            return ResponseEntity.ok("Food Deleted Sucessfully!" );

        }
    return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Food Item Not Found");
    }


}
