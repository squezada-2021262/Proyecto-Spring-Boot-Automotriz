package com.erickfolgar.sportfinal.controller;

import com.erickfolgar.sportfinal.model.Repuesto;
import com.erickfolgar.sportfinal.service.RepuestoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/repuestos")
public class RepuestoController {
    private final RepuestoService repuestoService;

    public RepuestoController(RepuestoService repuestoService) {
        this.repuestoService = repuestoService;
    }

    @GetMapping
    public List<Repuesto> getAllRepuestos() {
        return repuestoService.getAllRepuestos();
    }

    @GetMapping("/{id}")
    public Repuesto getRepuestoById(@PathVariable Integer id) {
        return repuestoService.getRepuestoById(id);
    }

    @PostMapping
    public ResponseEntity<Repuesto> createRepuesto(@RequestBody Repuesto repuesto) {
        Repuesto savedRepuesto = repuestoService.saveRepuesto(repuesto);
        return new ResponseEntity<>(savedRepuesto, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public String updateRepuesto(@PathVariable Integer id, @RequestBody Repuesto repuesto) {
        return repuestoService.updateRepuesto(id, repuesto);
    }

    @DeleteMapping("/{id}")
    public String deleteRepuesto(@PathVariable Integer id) {
        return repuestoService.deleteRepuesto(id);
    }
}