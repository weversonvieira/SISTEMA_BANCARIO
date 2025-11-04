package br.edu.infnet.weversonapi.repository;

import java.util.Optional;
import br.edu.infnet.weversonapi.model.domain.Vendedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface VendedorRepository extends JpaRepository<Vendedor, Integer> {

    Optional<Vendedor> findByCpf(String cpf);
}
