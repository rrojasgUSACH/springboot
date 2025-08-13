package com.example.nominas.service;

import com.example.nominas.model.Nomina;
import com.example.nominas.repository.NominaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class NominaService {

    @Autowired
    private NominaRepository repository;

    public List<Nomina> listarPorMes(String mes) {
        return repository.findByMes(mes);
    }

    public Nomina guardar(Nomina nomina) {
        return repository.save(nomina);
    }

    public Nomina actualizar(Long id, Nomina nomina) {
        return repository.save(nomina);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }
}