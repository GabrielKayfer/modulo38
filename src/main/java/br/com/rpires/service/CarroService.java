package br.com.rpires.service;

import java.time.Year;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import javax.annotation.PostConstruct;
import javax.ejb.Stateless;
import javax.inject.Inject;

import br.com.rpires.dao.ICarroDAO;
import br.com.rpires.domain.Acessorio;
import br.com.rpires.domain.Carro;
import br.com.rpires.exceptions.BusinessException;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.services.generic.GenericService;

@Stateless
public class CarroService extends GenericService<Carro, Long> implements ICarroService {

	@Inject
	private ICarroDAO carroDAO;

	public CarroService() {
		super(null);
	}

	@PostConstruct
	public void init() {
		this.dao = this.carroDAO;
	}

	@Override
	public Carro cadastrarComRegras(Carro carro)
			throws TipoChaveNaoEncontradaException, DAOException, BusinessException {
		validar(carro);
		return carroDAO.cadastrar(carro);
	}

	@Override
	public List<Carro> buscarComRelacionamentos() {
		return carroDAO.buscarComRelacionamentos();
	}

	private void validar(Carro carro) throws BusinessException {
		if (carro == null) {
			throw new BusinessException("O carro precisa ser informado.");
		}
		if (carro.getModelo() == null || carro.getModelo().trim().length() < 2) {
			throw new BusinessException("Informe um modelo com pelo menos 2 caracteres.");
		}
		if (carro.getMarca() == null || carro.getMarca().getNome() == null || carro.getMarca().getNome().trim().isEmpty()) {
			throw new BusinessException("Informe a marca do carro.");
		}
		if (carro.getMarca().getPaisOrigem() == null || carro.getMarca().getPaisOrigem().trim().isEmpty()) {
			throw new BusinessException("Informe o pais de origem da marca.");
		}
		if (carro.getAnoFabricacao() == null) {
			throw new BusinessException("Informe o ano de fabricacao.");
		}
		int currentYear = Year.now().getValue() + 1;
		if (carro.getAnoFabricacao() < 1950 || carro.getAnoFabricacao() > currentYear) {
			throw new BusinessException("O ano de fabricacao precisa estar entre 1950 e " + currentYear + ".");
		}
		if (carro.getPreco() == null || carro.getPreco().signum() <= 0) {
			throw new BusinessException("O preco precisa ser maior que zero.");
		}
		if (carro.getAcessorios() == null || carro.getAcessorios().isEmpty()) {
			throw new BusinessException("Informe ao menos um acessorio.");
		}
		Set<String> nomes = new HashSet<>();
		for (Acessorio acessorio : carro.getAcessorios()) {
			if (acessorio.getNome() == null || acessorio.getNome().trim().isEmpty()) {
				throw new BusinessException("Todos os acessorios precisam ter nome.");
			}
			String nome = acessorio.getNome().trim().toLowerCase();
			if (!nomes.add(nome)) {
				throw new BusinessException("Nao repita acessorios com o mesmo nome.");
			}
			if (acessorio.getDescricao() == null || acessorio.getDescricao().trim().isEmpty()) {
				acessorio.setDescricao("Acessorio " + acessorio.getNome().trim());
			}
		}
	}
}
