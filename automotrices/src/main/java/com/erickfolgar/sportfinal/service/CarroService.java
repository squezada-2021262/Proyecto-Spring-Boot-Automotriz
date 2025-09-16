package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Carro;
import java.util.List;

public interface CarroService {
    List<Carro> getAllAutomoviles();
    Carro getAutomovilById(Integer id);
    Carro saveAutomovil(Carro carro);
    String updateAutomovil(Integer id, Carro carro);
    String deleteAutomovil(Integer id);
}