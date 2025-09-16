package com.erickfolgar.sportfinal.controller;

import com.erickfolgar.sportfinal.model.Carro;
import com.erickfolgar.sportfinal.service.CarroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/Carros")
public class CarroController {
    private final CarroService carroService;

    public CarroController(CarroService carroService) {
        this.carroService = carroService;
    }

    @GetMapping
    public List<Carro> getAllAutomoviles() {
        return carroService.getAllAutomoviles();
    }

    @GetMapping("/{id}")
    public Carro getAutomovilById(@PathVariable Integer id) {
        return carroService.getAutomovilById(id);
    }

    @PostMapping
    public ResponseEntity<Carro> createAutomovil(@RequestBody Carro carro) {
        Carro savedCarro = carroService.saveAutomovil(carro);
        return new ResponseEntity<>(savedCarro, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public String updateAutomovil(@PathVariable Integer id, @RequestBody Carro carro) {
        return carroService.updateAutomovil(id, carro);
    }

    @DeleteMapping("/{id}")
    public String deleteAutomovil(@PathVariable Integer id) {
        return carroService.deleteAutomovil(id);
    }
}