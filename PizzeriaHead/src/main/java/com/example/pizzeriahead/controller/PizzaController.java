package com.example.pizzeriahead.controller;

import com.example.pizzeriahead.dto.PizzaDTO;
import com.example.pizzeriahead.dto.PizzaRequestDTO;
import com.example.pizzeriahead.service.PizzaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;



@RestController
@RequestMapping("/pizzeriahead/pizza")
public class PizzaController {
    @Autowired
    private PizzaService pizzaService;

    @GetMapping
    public Iterable<PizzaDTO> getallPizze() {
        return pizzaService.getAllPizze();
    }

    @PostMapping
    public PizzaDTO createPizzaOrder(@RequestBody PizzaRequestDTO pizza) {
        return pizzaService.savePizza(pizza);
    }

    @PutMapping("/{id}")
    public ResponseEntity<PizzaDTO> updatePizza(@PathVariable Long id, @RequestBody PizzaRequestDTO pizzaInfo) {
        return pizzaService.updatePizza(id, pizzaInfo)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePizza(@PathVariable Long id) {
        pizzaService.deletePizza(id);
        return ResponseEntity.noContent().build();
    }


}
