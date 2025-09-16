package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Venta;
import java.util.List;

public interface VentaService {
    List<Venta> getAllVentas();
    Venta getVentaById(Integer id);
    Venta saveVenta(Venta venta);
    String updateVenta(Integer id, Venta venta);
    String deleteVenta(Integer id);
}