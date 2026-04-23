package br.ulbra.controller;

import br.ulbra.model.Chamado;
import br.ulbra.service.ChamadoService;

import java.util.List;

public class ChamadoController {

    private ChamadoService service = new ChamadoService();

    public void salvar(Chamado chamado) {
        service.salvar(chamado);
    }

    public List<Chamado> listar() {
        return service.listar();
    }

    public Chamado buscarPorId(Long id) { 
        return service.buscarPorId(id);
    }

    public void atualizar(Chamado chamado) {
        service.atualizar(chamado);
    }

    public void excluir(Long id) {
        service.excluir(id);
    }
}