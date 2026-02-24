package com.controle.controlegastosbackend.service;

import com.controle.controlegastosbackend.model.Gasto;
import com.controle.controlegastosbackend.repository.GastoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GastoService {

    private final GastoRepository repository;

    public GastoService(GastoRepository repository) {
        this.repository = repository;
    }

    public Gasto adicionarGasto(Gasto gasto) {
        return repository.save(gasto);
    }

    public List<Gasto> listarGastos() {
        return repository.findAll();
    }

    public void deletarGasto(Long id) {
        repository.deleteById(id);
    }

    public Gasto atualizarGasto(Long id, Gasto gastoAtualizado) {
        Gasto gasto = repository.findById(id).orElseThrow();
        gasto.setNome(gastoAtualizado.getNome());
        gasto.setCategoria(gastoAtualizado.getCategoria());
        gasto.setValor(gastoAtualizado.getValor());
        gasto.setParcela(gastoAtualizado.getParcela());
        return repository.save(gasto);
    }
}