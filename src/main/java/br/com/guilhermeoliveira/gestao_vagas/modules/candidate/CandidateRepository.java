package br.com.guilhermeoliveira.gestao_vagas.modules.candidate;

import java.util.Optional;
import java.util.UUID;

import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.JpaRepository;



public interface CandidateRepository extends JpaRepository<CandidateEntity, UUID>{

    CandidateEntity save(@Valid CandidateEntity candidateEntity);

    Optional<CandidateEntity> findbyUsernameOrEmail(String username, String email);
}
