package br.ulbra.service;

import br.ulbra.dao.ChamadoDAO;
import br.ulbra.dao.ChamadoDAOImpl;
import br.ulbra.model.Chamado;

import java.util.List;

public class ChamadoService {

    private ChamadoDAO dao = new ChamadoDAOImpl();

    public void salvar(Chamado chamado) {

        if (chamado.getSolicitante() == null || chamado.getSolicitante().trim().isEmpty()) {
            throw new RuntimeException("O campo Solicitante é obrigatório!");
        }

        if (chamado.getProblemaRelatado() == null || chamado.getProblemaRelatado().trim().isEmpty()) {
            throw new RuntimeException("O campo Problema é obrigatório!");
        }

        if (chamado.getStatus() == null || chamado.getStatus().trim().isEmpty()) {
            chamado.setStatus("PENDENTE");
        }

        if (chamado.getPrioridade() == null || chamado.getPrioridade().trim().isEmpty()) {
            chamado.setPrioridade("MÉDIA");
        }

        dao.salvar(chamado);
    }

    public List<Chamado> listar() {
        return dao.listar();
    }

  public Chamado buscarPorId(Long id) {

        if (id == null) {
            throw new IllegalArgumentException("ID não pode ser nulo para busca!");
        }

        return dao.buscarPorId(id);
    }
    public void atualizar(Chamado chamado) {
       dao.atualizar(chamado);
    }       

    public void excluir(Long id) {

        if (id == null) {
            throw new RuntimeException("ID inválido para exclusão!");
        }

        dao.excluir(id);
    }
}
