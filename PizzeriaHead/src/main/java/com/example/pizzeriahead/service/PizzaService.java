package com.example.pizzeriahead.service;

import com.example.pizzeriahead.dto.PizzaDTO;
import com.example.pizzeriahead.dto.PizzaRequestDTO;
import com.example.pizzeriahead.repository.PizzaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PizzaService {

    @Autowired
    private PizzaRepository pizzaRepository;

    public List<PizzaDTO> getAllPizze() {
        return pizzaRepository.findAll().stream().map(PizzeriaMapper::toDTO).toList();
    }

    public PizzaDTO savePizza(PizzaRequestDTO request) {
        return PizzeriaMapper.toDTO(pizzaRepository.save(PizzeriaMapper.toEntity(request)));
    }

    public void deletePizza (Long id) {
        pizzaRepository.deleteById(id);
    }

    public Optional<PizzaDTO> updatePizza(Long id, PizzaRequestDTO request) {
        return pizzaRepository.findById(id).map(pizza -> {
            pizza.setNome(request.nome());
            pizza.setAggiunta(request.aggiunta());
            pizza.setRimozione(request.rimozione());
            pizza.setPrezzo(request.prezzo());
            return PizzeriaMapper.toDTO(pizzaRepository.save(pizza));
        });
    }
}
