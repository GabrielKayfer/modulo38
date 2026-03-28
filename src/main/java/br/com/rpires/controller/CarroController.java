package br.com.rpires.controller;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.stream.Collectors;

import javax.annotation.PostConstruct;
import javax.enterprise.context.SessionScoped;
import javax.faces.application.FacesMessage;
import javax.faces.context.FacesContext;
import javax.inject.Inject;
import javax.inject.Named;

import br.com.rpires.domain.Acessorio;
import br.com.rpires.domain.Carro;
import br.com.rpires.domain.Marca;
import br.com.rpires.exceptions.BusinessException;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.service.ICarroService;

@Named("carroController")
@SessionScoped
public class CarroController implements Serializable {

	private static final long serialVersionUID = 1L;

	private Carro carro;
	private List<Carro> carros;
	private List<String> acessorios;

	@Inject
	private ICarroService carroService;

	@PostConstruct
	public void init() {
		novo();
		carregarCarros();
	}

	public void salvar() {
		try {
			carro.setAcessorios(criarAcessorios());
			carroService.cadastrarComRegras(carro);
			addMessage(FacesMessage.SEVERITY_INFO, "Sucesso", "Carro salvo com sucesso.");
			novo();
			carregarCarros();
		} catch (BusinessException | TipoChaveNaoEncontradaException | DAOException e) {
			addMessage(FacesMessage.SEVERITY_ERROR, "Erro", e.getMessage());
		}
	}

	public void novo() {
		carro = new Carro();
		carro.setMarca(new Marca());
		acessorios = new ArrayList<>();
	}

	public String descreverAcessorios(Carro carro) {
		return carro.getAcessorios().stream()
				.map(Acessorio::getNome)
				.sorted()
				.collect(Collectors.joining(", "));
	}

	private void carregarCarros() {
		Collection<Carro> lista = carroService.buscarComRelacionamentos();
		carros = new ArrayList<>(lista);
	}

	private java.util.Set<Acessorio> criarAcessorios() {
		return acessorios.stream()
				.map(String::trim)
				.filter(valor -> !valor.isEmpty())
				.distinct()
				.map(valor -> {
					Acessorio acessorio = new Acessorio();
					acessorio.setNome(valor);
					acessorio.setDescricao("Acessorio " + valor);
					return acessorio;
				})
				.collect(Collectors.toCollection(java.util.LinkedHashSet::new));
	}

	private void addMessage(FacesMessage.Severity severity, String summary, String detail) {
		FacesContext.getCurrentInstance().addMessage(null, new FacesMessage(severity, summary, detail));
	}

	public Carro getCarro() {
		return carro;
	}

	public void setCarro(Carro carro) {
		this.carro = carro;
	}

	public List<Carro> getCarros() {
		return carros;
	}

	public List<String> getAcessorios() {
		return acessorios;
	}

	public void setAcessorios(List<String> acessorios) {
		this.acessorios = acessorios;
	}
}
