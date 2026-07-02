package com.java.kayo.MagicFridgeAI.service;

import com.java.kayo.MagicFridgeAI.FoodDTO.FoodDTO;
import com.java.kayo.MagicFridgeAI.FoodMapper.FoodMapper;
import com.java.kayo.MagicFridgeAI.model.FoodItem;
import com.java.kayo.MagicFridgeAI.repository.FoodItemRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FoodItemService {

    private final FoodMapper foodMapper;
    private final FoodItemRepository foodItemRepository;

    public FoodItemService(FoodMapper foodMapper, FoodItemRepository foodItemRepository) {
        this.foodMapper = foodMapper;
        this.foodItemRepository = foodItemRepository;
    }

    //    GET
    public List<FoodDTO> Listar(){

        List<FoodItem> foodItems = foodItemRepository.findAll();
        return foodItems.stream()
                .map(foodMapper::map)
                .collect(Collectors.toList());

    }
    public FoodDTO ListarPorId(Long id){
        Optional<FoodItem> fooditem = foodItemRepository.findById(id);
        return fooditem.map(foodMapper::map).orElse(null);

    }
//    POST
public FoodDTO criar(FoodDTO foodDTO){
       FoodItem foodItem = foodMapper.map(foodDTO);
       foodItem = foodItemRepository.save(foodItem);
       return foodMapper.map(foodItem);
}
//    UPDATE
    public FoodDTO atualizar(Long id, FoodDTO foodDTO) {
        Optional<FoodItem> foodExistente = foodItemRepository.findById(id);
        if (foodExistente.isPresent()) {
            FoodItem foodAtualizado = foodMapper.map(foodDTO);
            foodAtualizado.setId(id);
            FoodItem foodSalvo = foodItemRepository.save(foodAtualizado);
            return foodMapper.map(foodSalvo);
        }
        return null;
    }
//    DELETE
    public void deletar(Long id){
        foodItemRepository.deleteById(id);
    }

}
