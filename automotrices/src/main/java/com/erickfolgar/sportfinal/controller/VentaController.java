package com.erickfolgar.sportfinal.controller;

import com.erickfolgar.sportfinal.model.Venta;
import com.erickfolgar.sportfinal.service.VentaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/ventas")
public class VentaController {
    private final VentaService ventaService;

    public VentaController(VentaService ventaService) {
        this.ventaService = ventaService;
    }

    @GetMapping
    public List<Venta> getAllVentas() {
        return ventaService.getAllVentas();
    }

    @GetMapping("/{id}")
    public Venta getVentaById(@PathVariable Integer id) {
        return ventaService.getVentaById(id);
    }

    @PostMapping
    public ResponseEntity<Venta> createVenta(@RequestBody Venta venta) {
        Venta savedVenta = ventaService.saveVenta(venta);
        return new ResponseEntity<>(savedVenta, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public String updateVenta(@PathVariable Integer id, @RequestBody Venta venta) {
        return ventaService.updateVenta(id, venta);
    }

    @DeleteMapping("/{id}")
    public String deleteVenta(@PathVariable Integer id) {
        return ventaService.deleteVenta(id);
    }
}