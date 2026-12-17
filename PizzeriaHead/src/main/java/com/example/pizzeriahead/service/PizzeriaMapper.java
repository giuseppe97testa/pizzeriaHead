package com.example.pizzeriahead.service;

import com.example.pizzeriahead.dto.PizzaDTO;
import com.example.pizzeriahead.dto.PizzaRequestDTO;
import com.example.pizzeriahead.dto.PizzaioloDTO;
import com.example.pizzeriahead.dto.PizzaioloRequestDTO;
import com.example.pizzeriahead.model.Pizza;
import com.example.pizzeriahead.model.Pizzaiolo;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

final class PizzeriaMapper {
    private PizzeriaMapper() {
    }

    static PizzaDTO toDTO(Pizza pizza) {
        return new PizzaDTO(pizza.getId(), pizza.getNome(), pizza.getAggiunta(), pizza.getRimozione(), pizza.getPrezzo());
    }

    static PizzaioloDTO toDTO(Pizzaiolo pizzaiolo) {
        Set<Pizza> pizze = pizzaiolo.getPizze();
        List<PizzaDTO> pizzaDTOs = pizze == null ? null : pizze.stream().map(PizzeriaMapper::toDTO).toList();
        return new PizzaioloDTO(pizzaiolo.getId(), pizzaiolo.getNome(), pizzaiolo.getCognome(), pizzaiolo.getEta(), pizzaDTOs);
    }

    static Pizza toEntity(PizzaRequestDTO request) {
        Pizzaiolo pizzaiolo = request.pizzaiolo() == null ? null : toEntity(request.pizzaiolo());
        return toPizza(request, pizzaiolo);
    }

    static Pizzaiolo toEntity(PizzaioloRequestDTO request) {
        Pizzaiolo pizzaiolo = new Pizzaiolo(request.id(), request.nome(), request.cognome(), request.eta());
        if (request.pizze() != null) {
            Set<Pizza> pizze = new LinkedHashSet<>();
            for (PizzaRequestDTO pizza : request.pizze()) {
                pizze.add(toPizza(pizza, pizzaiolo));
            }
            pizzaiolo.setPizze(pizze);
        }
        return pizzaiolo;
    }

    private static Pizza toPizza(PizzaRequestDTO request, Pizzaiolo pizzaiolo) {
        Pizza pizza = new Pizza(request.id(), request.nome(), request.aggiunta(), request.rimozione(), request.prezzo());
        pizza.setPizzaiolo(pizzaiolo);
        return pizza;
    }
}
