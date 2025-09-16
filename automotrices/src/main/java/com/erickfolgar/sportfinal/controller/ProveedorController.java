package com.erickfolgar.sportfinal.controller;

import com.erickfolgar.sportfinal.model.Proveedor;
import com.erickfolgar.sportfinal.service.ProveedorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedorController {
    private final ProveedorService proveedorService;

    public ProveedorController(ProveedorService proveedorService) {
        this.proveedorService = proveedorService;
    }

    @GetMapping
    public List<Proveedor> getAllProveedores() {
        return proveedorService.getAllProveedores();
    }

    @GetMapping("/{id}")
    public Proveedor getProveedorById(@PathVariable Integer id) {
        return proveedorService.getProveedorById(id);
    }

    @PostMapping
    public ResponseEntity<Proveedor> createProveedor(@RequestBody Proveedor proveedor) {
        Proveedor savedProveedor = proveedorService.saveProveedor(proveedor);
        return new ResponseEntity<>(savedProveedor, HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public String updateProveedor(@PathVariable Integer id, @RequestBody Proveedor proveedor) {
        return proveedorService.updateProveedor(id, proveedor);
    }

    @DeleteMapping("/{id}")
    public String deleteProveedor(@PathVariable Integer id) {
        return proveedorService.deleteProveedor(id);
    }
}