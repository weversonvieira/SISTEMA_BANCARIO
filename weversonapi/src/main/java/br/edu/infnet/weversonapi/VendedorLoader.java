package br.edu.infnet.weversonapi;

import br.edu.infnet.weversonapi.model.domain.Endereco;
import br.edu.infnet.weversonapi.model.domain.Vendedor;
import br.edu.infnet.weversonapi.model.domain.service.VendedorService;
import org.springframework.boot.ApplicationArguments;

import java.io.BufferedReader;
import java.io.FileReader;
import java.util.Collection;

public class VendedorLoader {
	private final VendedorService vendedorService;

	public VendedorLoader(VendedorService vendedorService) {
		this.vendedorService = vendedorService;
	}

	public void run(ApplicationArguments args) throws Exception {

		FileReader arquivo = new FileReader("vendedores-listagem.csv");
		BufferedReader leitura = new BufferedReader(arquivo);

		String linha = leitura.readLine();
		String[] campos = null;

		while(linha != null) {

			campos = linha.split(";");

			Endereco endereco = new Endereco();
			endereco.setCep(campos[7]);
			endereco.setBairro(null);
			endereco.setEstado(null);
			endereco.setLocalidade(null);
			endereco.setLogradouro(null);
			endereco.setUf(null);

			Vendedor vendedor = new Vendedor();
			vendedor.setNome(campos[0]);
			vendedor.setEmail(campos[1]);
			vendedor.setCpf(campos[2]);
			vendedor.setTelefone(campos[3]);
			vendedor.setMatricula(Integer.valueOf(campos[4]));
			vendedor.setSalario(Double.valueOf(campos[5]));
			vendedor.setAtivo(Boolean.valueOf(campos[6]));
			vendedor.setEndereco(endereco);

			vendedorService.incluir(vendedor);

			linha = leitura.readLine();
		}

		Collection<Vendedor> vendedores = vendedorService.obterLista();

		vendedores.forEach(System.out::println);

		leitura.close();
	}
}
