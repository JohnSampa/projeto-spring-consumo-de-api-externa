package john.samp.lab_padroes_projeto_spring.service.impl;

import john.samp.lab_padroes_projeto_spring.model.Cliente;
import john.samp.lab_padroes_projeto_spring.model.Endereco;
import john.samp.lab_padroes_projeto_spring.repository.ClienteRepository;
import john.samp.lab_padroes_projeto_spring.repository.EnderecoRepository;
import john.samp.lab_padroes_projeto_spring.service.ClienteService;
import john.samp.lab_padroes_projeto_spring.service.ViaCepService;
import org.jspecify.annotations.NonNull;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ClienteServiceImpl implements ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private EnderecoRepository enderecoRepository;

    @Autowired
    private ViaCepService viaCepService;

    @Override
    public Iterable<Cliente> buscarTodos() {
        return clienteRepository.findAll();
    }

    @Override
    public Cliente buscarPorId(Long id) {
        Optional<Cliente> cliente = clienteRepository.findById(id);
        return cliente.orElse(null);
    }

    @Override
    public Cliente inserir(Cliente cliente) {
        return saveCepAndClient(cliente);
    }

    @Override
    public Cliente atualizar(Long id,Cliente cliente) {
        Cliente atualizado = buscarPorId(id);
        if (atualizado != null) return atualizado;

        return saveCepAndClient(cliente);
    }

    @Override
    public void deletar(Long id) {
        clienteRepository.deleteById(id);
    }

    private @NonNull Cliente saveCepAndClient(Cliente cliente) {
        Endereco endereco = enderecoRepository.findById(cliente.getEndereco().getCep()).orElseGet(() -> {
            Endereco cep = viaCepService.buscarPorCep(cliente.getEndereco().getCep());
            return enderecoRepository.save(cep);
        });

        cliente.setEndereco(endereco);
        return clienteRepository.save(cliente);
    }
}
