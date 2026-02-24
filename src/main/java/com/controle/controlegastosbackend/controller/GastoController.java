package com.controle.controlegastosbackend.controller;

import com.controle.controlegastosbackend.model.Gasto;
import com.controle.controlegastosbackend.service.GastoService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/gastos")
@CrossOrigin("*") // permite o app Expo acessar a API
public class GastoController {

    private final GastoService service;

    public GastoController(GastoService service) {
        this.service = service;
    }

    @GetMapping
    public List<Gasto> listar() {
        return service.listarGastos();
    }

    @PostMapping
    public Gasto adicionar(@RequestBody Gasto gasto) {
        return service.adicionarGasto(gasto);
    }

    @PutMapping("/{id}")
    public Gasto atualizar(@PathVariable Long id, @RequestBody Gasto gasto) {
        return service.atualizarGasto(id, gasto);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id) {
        service.deletarGasto(id);
    }
}