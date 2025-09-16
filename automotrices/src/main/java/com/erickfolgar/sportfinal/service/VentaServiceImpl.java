package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Venta;
import com.erickfolgar.sportfinal.repository.VentaRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class VentaServiceImpl implements VentaService {

    private final VentaRepository ventaRepository;

    public VentaServiceImpl(VentaRepository ventaRepository) {
        this.ventaRepository = ventaRepository;
    }

    @Override
    public List<Venta> getAllVentas() {
        return ventaRepository.findAll();
    }

    @Override
    public Venta getVentaById(Integer id) {
        return ventaRepository.findById(id).orElse(null);
    }

    @Override
    public Venta saveVenta(Venta venta) {
        return ventaRepository.save(venta);
    }

    @Override
    public String updateVenta(Integer id, Venta venta) {
        Venta existingVenta = ventaRepository.findById(id).orElse(null);
        if (existingVenta != null) {
            existingVenta.setFechaVenta(venta.getFechaVenta());
            existingVenta.setTotal(venta.getTotal());
            existingVenta.setRepuesto(venta.getRepuesto());
            ventaRepository.save(existingVenta);
            return "Se han actualizado los datos de la venta";
        }
        return "No se pudo actualizar la venta. El ID no existe.";
    }

    @Override
    public String deleteVenta(Integer id) {
        if (ventaRepository.existsById(id)) {
            ventaRepository.deleteById(id);
            return "Se ha eliminado la venta de la base de datos";
        }
        return "No se pudo eliminar la venta. El ID no existe.";
    }
}