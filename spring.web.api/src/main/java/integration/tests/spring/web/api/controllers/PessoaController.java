package integration.tests.spring.web.api.controllers;

import integration.tests.spring.web.api.services.PessoaService;
import org.springframework.web.bind.annotation.RequestMapping;
import integration.tests.spring.web.api.model.Pessoa;
import org.springframework.stereotype.Controller;
import org.springframework.http.ResponseEntity;
import lombok.AllArgsConstructor;

@Controller
@AllArgsConstructor
@RequestMapping("/pessoa")
public class PessoaController {
    private final PessoaService _pessoaService;

    public ResponseEntity<Pessoa> salvar(Pessoa pessoa) {
        return ResponseEntity.ok(_pessoaService.salvar(pessoa));
    }
}