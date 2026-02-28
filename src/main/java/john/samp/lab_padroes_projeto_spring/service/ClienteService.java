package john.samp.lab_padroes_projeto_spring.service;

import john.samp.lab_padroes_projeto_spring.model.Cliente;

public interface ClienteService {

    Iterable<Cliente> buscarTodos();

    Cliente buscarPorId(Long id);

    Cliente inserir(Cliente cliente);

    Cliente atualizar(Long id,Cliente cliente);

    void deletar(Long id);
}
