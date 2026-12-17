package com.example.pizzeriahead.controller;


import com.example.pizzeriahead.dto.PizzaioloDTO;
import com.example.pizzeriahead.dto.PizzaioloRequestDTO;
import com.example.pizzeriahead.service.PizzaioloService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/pizzeriahead/pizzaioli")

public class PizzaioloController {
    @Autowired
    private PizzaioloService pizzaioloService;

    @GetMapping
    public Iterable<PizzaioloDTO> getAllPizzaioli() {
        return pizzaioloService.getAllPizzaiolo();
    }

    @GetMapping("/{id}")
    public ResponseEntity<PizzaioloDTO> getPizzaioloById(@PathVariable Long id) {
        return pizzaioloService.getPizzaiolobyId(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/numeropizze/{id}")
    public ResponseEntity<Long> countPizzeByPizzaiolo(@PathVariable Long id) {
        long count = pizzaioloService.conteggioPizzePizzaiolo(id);
        return ResponseEntity.ok(count);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PizzaioloDTO> updatePizzaiolo(
            @PathVariable Long id, @RequestBody PizzaioloRequestDTO pizzaioloDetails
    ) {
        return pizzaioloService.updatePizzaiolo(id, pizzaioloDetails)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PostMapping
    public PizzaioloDTO createPizzaiolo(@RequestBody PizzaioloRequestDTO pizzaiolo) {
        return pizzaioloService.savePizzaiolo(pizzaiolo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePizzaiolo(@PathVariable Long id) {
        pizzaioloService.deletePizzaiolo(id);
        return ResponseEntity.noContent().build();
    }



}
