package com.java.kayo.MagicFridgeAI.FoodMapper;

import com.java.kayo.MagicFridgeAI.FoodDTO.FoodDTO;
import com.java.kayo.MagicFridgeAI.model.FoodItem;
import org.springframework.stereotype.Component;

@Component
public class FoodMapper {

    public FoodItem map(FoodDTO foodDTO) {

        FoodItem foodItem = new FoodItem();

        foodItem.setId(foodDTO.getId());
        foodItem.setNome(foodDTO.getNome());
        foodItem.setQuantidade(foodDTO.getQuantidade());
        foodItem.setValidade(foodDTO.getValidade());
        foodItem.setCategoria(foodDTO.getCategoria());

        return foodItem;
    }

    public FoodDTO map(FoodItem foodItem) {

        FoodDTO foodDTO = new FoodDTO();

        foodDTO.setId(foodItem.getId());
        foodDTO.setNome(foodItem.getNome());
        foodDTO.setQuantidade(foodItem.getQuantidade());
        foodDTO.setValidade(foodItem.getValidade());
        foodDTO.setCategoria(foodItem.getCategoria());

        return foodDTO;

    }

}
