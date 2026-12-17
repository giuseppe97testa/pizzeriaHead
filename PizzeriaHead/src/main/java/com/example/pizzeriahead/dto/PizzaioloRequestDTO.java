package com.example.pizzeriahead.dto;

import java.util.List;

public record PizzaioloRequestDTO(Long id, String nome, String cognome, Integer eta, List<PizzaRequestDTO> pizze) {
}
