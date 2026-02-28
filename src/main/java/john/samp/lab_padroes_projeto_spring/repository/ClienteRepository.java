package john.samp.lab_padroes_projeto_spring.repository;

import john.samp.lab_padroes_projeto_spring.model.Cliente;
import org.springframework.data.repository.CrudRepository;

public interface ClienteRepository extends CrudRepository<Cliente,Long> {
}
