package br.com.guilhermeoliveira.gestao_vagas.modules.candidate.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.com.guilhermeoliveira.gestao_vagas.modules.candidate.CandidateEntity;
import br.com.guilhermeoliveira.gestao_vagas.modules.candidate.CandidateRepository;
import jakarta.validation.Valid;

@RequestMapping("/candidate")
@RestController

public class CandidateController {
    
    @Autowired
    private CandidateRepository candidateRepository;

    @PostMapping("/")
    public CandidateEntity create(@Valid @RequestBody CandidateEntity candidateEntity) {
        this.candidateRepository.findbyUsernameOrEmail(candidateEntity.getUsername(), candidateEntity.getEmail());


        
        return this.candidateRepository.save(candidateEntity);
    }


}
