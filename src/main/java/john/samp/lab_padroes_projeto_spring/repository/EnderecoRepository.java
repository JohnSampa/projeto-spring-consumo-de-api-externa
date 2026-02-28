package john.samp.lab_padroes_projeto_spring.repository;

import john.samp.lab_padroes_projeto_spring.model.Endereco;
import org.springframework.data.repository.CrudRepository;

public interface EnderecoRepository extends CrudRepository<Endereco, String> {
}
