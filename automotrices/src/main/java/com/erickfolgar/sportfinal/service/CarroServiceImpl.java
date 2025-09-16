package com.erickfolgar.sportfinal.service;

import com.erickfolgar.sportfinal.model.Carro;
import com.erickfolgar.sportfinal.repository.CarroRepository;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CarroServiceImpl implements CarroService {

    private final CarroRepository carroRepository;

    public CarroServiceImpl(CarroRepository carroRepository) {
        this.carroRepository = carroRepository;
    }

    @Override
    public List<Carro> getAllAutomoviles() {
        return carroRepository.findAll();
    }

    @Override
    public Carro getAutomovilById(Integer id) {
        return carroRepository.findById(id).orElse(null);
    }

    @Override
    public Carro saveAutomovil(Carro carro) {
        return carroRepository.save(carro);
    }

    @Override
    public String updateAutomovil(Integer id, Carro carro) {
        Carro existingCarro = carroRepository.findById(id).orElse(null);
        if (existingCarro != null) {
            existingCarro.setMarca(carro.getMarca());
            existingCarro.setModelo(carro.getModelo());
            existingCarro.setAnio(carro.getAnio());
            existingCarro.setColor(carro.getColor());
            carroRepository.save(existingCarro);
            return "Se han actualizado los datos del carro";
        }
        return "No se pudo actualizar el carro. El ID no existe.";
    }

    @Override
    public String deleteAutomovil(Integer id) {
        if (carroRepository.existsById(id)) {
            carroRepository.deleteById(id);
            return "Se ha eliminado el carro de la base de datos";
        }
        return "No se pudo eliminar el carro. El ID no existe.";
    }
}