package com.example.nominas.repository;

import com.example.nominas.model.Nomina;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface NominaRepository extends JpaRepository<Nomina, Long> {
    List<Nomina> findByMes(String mes);
}