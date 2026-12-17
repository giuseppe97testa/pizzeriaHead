package com.example.pizzeriahead.dto;

public record PizzaRequestDTO(
        Long id, String nome, String aggiunta, String rimozione, float prezzo, PizzaioloRequestDTO pizzaiolo
) {
}
