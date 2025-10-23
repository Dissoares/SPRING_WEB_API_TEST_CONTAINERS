package integration.tests.spring.web.api.services;

import integration.tests.spring.web.api.repositorys.PessoaRepository;
import integration.tests.spring.web.api.model.Pessoa;
import org.springframework.stereotype.Service;
import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class PessoaService {
    private final PessoaRepository _pessoaRepository;

    public Pessoa salvar(Pessoa pessoa) {
        return _pessoaRepository.save(pessoa);
    }
}
