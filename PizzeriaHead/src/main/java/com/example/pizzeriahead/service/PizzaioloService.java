package com.example.pizzeriahead.service;

import com.example.pizzeriahead.dto.PizzaioloDTO;
import com.example.pizzeriahead.dto.PizzaioloRequestDTO;
import com.example.pizzeriahead.model.Pizzaiolo;
import com.example.pizzeriahead.repository.PizzaioloRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
public class PizzaioloService {
    @Autowired
    private PizzaioloRepository pizzaioloRepository;

    @Transactional(readOnly = true)
    public List<PizzaioloDTO> getAllPizzaiolo() {
        return pizzaioloRepository.findAll().stream().map(PizzeriaMapper::toDTO).toList();
    }

    @Transactional(readOnly = true)
    public Optional<PizzaioloDTO> getPizzaiolobyId(Long id) {
        return pizzaioloRepository.findById(id).map(PizzeriaMapper::toDTO);
    }

    @Transactional
    public PizzaioloDTO savePizzaiolo(PizzaioloRequestDTO request) {
        return PizzeriaMapper.toDTO(pizzaioloRepository.save(PizzeriaMapper.toEntity(request)));
    }

    public void deletePizzaiolo (Long id) {
        pizzaioloRepository.deleteById(id);
    }

    @Transactional
    public Optional<PizzaioloDTO> updatePizzaiolo(Long id, PizzaioloRequestDTO request) {
        return pizzaioloRepository.findById(id).map(pizzaiolo -> {
            pizzaiolo.setNome(request.nome());
            pizzaiolo.setCognome(request.cognome());
            pizzaiolo.setEta(request.eta());
            return PizzeriaMapper.toDTO(pizzaioloRepository.save(pizzaiolo));
        });
    }

    @Transactional(readOnly = true)
    public long conteggioPizzePizzaiolo(long id) {
        Pizzaiolo pizzaiolo = pizzaioloRepository.findById(id).orElse(null);
        if (pizzaiolo!= null) {
            return pizzaiolo.getPizze().size();
        }
        return 0;
    }

}
