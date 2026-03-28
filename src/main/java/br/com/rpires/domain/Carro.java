package br.com.rpires.domain;

import java.math.BigDecimal;
import java.util.LinkedHashSet;
import java.util.Set;

import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "TB_CARRO")
@NamedQuery(name = "Carro.buscarComRelacionamentos",
		query = "select distinct c from Carro c "
			+ "join fetch c.marca "
			+ "left join fetch c.acessorios "
			+ "order by c.modelo")
public class Carro implements Persistente {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "carro_seq")
	@SequenceGenerator(name = "carro_seq", sequenceName = "sq_carro", allocationSize = 1, initialValue = 1)
	private Long id;

	@Column(name = "MODELO", nullable = false, length = 100)
	private String modelo;

	@Column(name = "ANO_FABRICACAO", nullable = false)
	private Integer anoFabricacao;

	@Column(name = "COR", nullable = false, length = 50)
	private String cor;

	@Column(name = "PRECO", nullable = false, precision = 12, scale = 2)
	private BigDecimal preco;

	@ManyToOne(optional = false, cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_MARCA_FK", nullable = false)
	private Marca marca = new Marca();

	@ManyToMany(cascade = { CascadeType.PERSIST, CascadeType.MERGE }, fetch = FetchType.LAZY)
	@JoinTable(name = "TB_CARRO_ACESSORIO",
		joinColumns = @JoinColumn(name = "ID_CARRO_FK"),
		inverseJoinColumns = @JoinColumn(name = "ID_ACESSORIO_FK"))
	private Set<Acessorio> acessorios = new LinkedHashSet<>();

	@Override
	public Long getId() {
		return id;
	}

	@Override
	public void setId(Long id) {
		this.id = id;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Integer getAnoFabricacao() {
		return anoFabricacao;
	}

	public void setAnoFabricacao(Integer anoFabricacao) {
		this.anoFabricacao = anoFabricacao;
	}

	public String getCor() {
		return cor;
	}

	public void setCor(String cor) {
		this.cor = cor;
	}

	public BigDecimal getPreco() {
		return preco;
	}

	public void setPreco(BigDecimal preco) {
		this.preco = preco;
	}

	public Marca getMarca() {
		return marca;
	}

	public void setMarca(Marca marca) {
		this.marca = marca;
	}

	public Set<Acessorio> getAcessorios() {
		return acessorios;
	}

	public void setAcessorios(Set<Acessorio> acessorios) {
		this.acessorios = acessorios;
	}
}
