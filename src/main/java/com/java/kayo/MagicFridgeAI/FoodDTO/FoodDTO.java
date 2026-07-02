package com.java.kayo.MagicFridgeAI.FoodDTO;

import com.java.kayo.MagicFridgeAI.Enums.Categoria;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class FoodDTO {

    private Long id;

    private String nome;

    private Integer quantidade;

    private LocalDate validade;

    private Categoria categoria;
}
