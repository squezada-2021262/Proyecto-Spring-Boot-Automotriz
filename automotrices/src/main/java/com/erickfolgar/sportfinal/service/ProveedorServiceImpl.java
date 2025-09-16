package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Proveedor;
import com.erickfolgar.sportfinal.repository.ProveedorRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class ProveedorServiceImpl implements ProveedorService {

    private final ProveedorRepository proveedorRepository;

    public ProveedorServiceImpl(ProveedorRepository proveedorRepository) {
        this.proveedorRepository = proveedorRepository;
    }

    @Override
    public List<Proveedor> getAllProveedores() {
        return proveedorRepository.findAll();
    }

    @Override
    public Proveedor getProveedorById(Integer id) {
        return proveedorRepository.findById(id).orElse(null);
    }

    @Override
    public Proveedor saveProveedor(Proveedor proveedor) {
        return proveedorRepository.save(proveedor);
    }

    @Override
    public String updateProveedor(Integer id, Proveedor proveedor) {
        Proveedor existingProveedor = proveedorRepository.findById(id).orElse(null);
        if (existingProveedor != null) {
            existingProveedor.setNombre(proveedor.getNombre());
            existingProveedor.setContacto(proveedor.getContacto());
            proveedorRepository.save(existingProveedor);
            return "Se han actualizado los datos del proveedor";
        }
        return "No se pudo actualizar el proveedor. El ID no existe.";
    }

    @Override
    public String deleteProveedor(Integer id) {
        if (proveedorRepository.existsById(id)) {
            proveedorRepository.deleteById(id);
            return "Se ha eliminado el proveedor de la base de datos";
        }
        return "No se pudo eliminar el proveedor. El ID no existe.";
    }
}