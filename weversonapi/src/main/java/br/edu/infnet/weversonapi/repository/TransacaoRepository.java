package br.edu.infnet.weversonapi.repository;

import br.edu.infnet.weversonapi.model.domain.Transacao;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TransacaoRepository extends JpaRepository<Transacao, Integer> {
}
