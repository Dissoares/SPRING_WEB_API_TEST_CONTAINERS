package integration.tests.spring.web.api.repositorys;

import org.springframework.data.jpa.repository.JpaRepository;
import integration.tests.spring.web.api.model.Pessoa;
import org.springframework.stereotype.Repository;

@Repository
public interface PessoaRepository extends JpaRepository<Pessoa, Long > {
}
