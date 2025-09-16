package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Proveedor;
import java.util.List;

public interface ProveedorService {
    List<Proveedor> getAllProveedores();
    Proveedor getProveedorById(Integer id);
    Proveedor saveProveedor(Proveedor proveedor);
    String updateProveedor(Integer id, Proveedor proveedor);
    String deleteProveedor(Integer id);
}