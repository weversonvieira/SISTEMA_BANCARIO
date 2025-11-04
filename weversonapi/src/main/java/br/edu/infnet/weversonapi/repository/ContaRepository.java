package br.edu.infnet.weversonapi.repository;

import br.edu.infnet.weversonapi.model.domain.Cliente;
import br.edu.infnet.weversonapi.model.domain.ContaCorrente;
import br.edu.infnet.weversonapi.model.domain.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ContaRepository extends JpaRepository<ContaCorrente, Integer> {
    Optional<ContaCorrente> findByNumero(String numero);

}
