package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Repuesto;
import java.util.List;

public interface RepuestoService {
    List<Repuesto> getAllRepuestos();
    Repuesto getRepuestoById(Integer id);
    Repuesto saveRepuesto(Repuesto repuesto);
    String updateRepuesto(Integer id, Repuesto repuesto);
    String deleteRepuesto(Integer id);
}