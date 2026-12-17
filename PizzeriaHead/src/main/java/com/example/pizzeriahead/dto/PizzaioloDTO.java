package com.example.pizzeriahead.dto;

import java.util.List;

public record PizzaioloDTO(Long id, String nome, String cognome, Integer eta, List<PizzaDTO> pizze) {
}
