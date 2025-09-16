package com.erickfolgar.sportfinal.repository;

import com.erickfolgar.sportfinal.model.Carro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarroRepository extends JpaRepository<Carro, Integer> {
}