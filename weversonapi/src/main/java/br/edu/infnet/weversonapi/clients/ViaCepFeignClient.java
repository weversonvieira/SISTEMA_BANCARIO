package br.edu.infnet.weversonapi.clients;

import br.edu.infnet.weversonapi.model.domain.Endereco;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.cloud.openfeign.FeignClient;

@FeignClient(name = "viacep", url = "${api.viacep.url}")
public interface ViaCepFeignClient {

    @GetMapping("/{cep}/json/")
    Endereco findByCep(@PathVariable String cep);
}
