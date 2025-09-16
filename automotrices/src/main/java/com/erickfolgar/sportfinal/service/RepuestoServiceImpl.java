package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Repuesto;
import com.erickfolgar.sportfinal.repository.RepuestoRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class RepuestoServiceImpl implements RepuestoService {

    private final RepuestoRepository repuestoRepository;

    public RepuestoServiceImpl(RepuestoRepository repuestoRepository) {
        this.repuestoRepository = repuestoRepository;
    }

    @Override
    public List<Repuesto> getAllRepuestos() {
        return repuestoRepository.findAll();
    }

    @Override
    public Repuesto getRepuestoById(Integer id) {
        return repuestoRepository.findById(id).orElse(null);
    }

    @Override
    public Repuesto saveRepuesto(Repuesto repuesto) {
        return repuestoRepository.save(repuesto);
    }

    @Override
    public String updateRepuesto(Integer id, Repuesto repuesto) {
        Repuesto existingRepuesto = repuestoRepository.findById(id).orElse(null);
        if (existingRepuesto != null) {
            existingRepuesto.setNombre(repuesto.getNombre());
            existingRepuesto.setDescripcion(repuesto.getDescripcion());
            existingRepuesto.setPrecio(repuesto.getPrecio());
            existingRepuesto.setStock(repuesto.getStock());
            existingRepuesto.setProveedor(repuesto.getProveedor());
            repuestoRepository.save(existingRepuesto);
            return "Se han actualizado los datos del repuesto";
        }
        return "No se pudo actualizar el repuesto. El ID no existe.";
    }

    @Override
    public String deleteRepuesto(Integer id) {
        if (repuestoRepository.existsById(id)) {
            repuestoRepository.deleteById(id);
            return "Se ha eliminado el repuesto de la base de datos";
        }
        return "No se pudo eliminar el repuesto. El ID no existe.";
    }
}