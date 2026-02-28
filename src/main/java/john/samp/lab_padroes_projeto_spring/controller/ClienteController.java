package john.samp.lab_padroes_projeto_spring.controller;

import john.samp.lab_padroes_projeto_spring.model.Cliente;
import john.samp.lab_padroes_projeto_spring.service.ClienteService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ResponseEntity<Iterable<Cliente>> buscarTodos() {
        return ResponseEntity.ok(clienteService.buscarTodos());
    }

    @GetMapping("{id}")
    public ResponseEntity<Cliente> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.buscarPorId(id));
    }

    @PostMapping
    public ResponseEntity<Cliente> save(@RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.inserir(cliente));
    }

    @PutMapping("id")
    public ResponseEntity<Cliente> atualizar(@PathVariable Long id ,@RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.atualizar(id,cliente));
    }

    @DeleteMapping("{id}")
    public ResponseEntity<Void> deletar(Long id) {
        clienteService.deletar(id);
        return ResponseEntity.ok().build();
    }
}

