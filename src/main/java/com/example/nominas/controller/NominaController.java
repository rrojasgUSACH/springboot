package com.example.nominas.controller;

import com.example.nominas.model.Nomina;
import com.example.nominas.service.NominaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/nominas")
public class NominaController {

    @Autowired
    private NominaService service;

    @GetMapping
    public List<Nomina> getByMes(@RequestParam String mes) {
        return service.listarPorMes(mes);
    }

    @PostMapping
    public Nomina save(@RequestBody Nomina nomina) {
        return service.guardar(nomina);
    }

    @PutMapping("/{id}")
    public Nomina update(@PathVariable Long id, @RequestBody Nomina nomina) {
        return service.actualizar(id, nomina);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id) {
        service.eliminar(id);
    }
}