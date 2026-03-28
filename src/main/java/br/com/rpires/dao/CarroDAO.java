package br.com.rpires.dao;

import java.util.List;

import javax.ejb.Stateless;
import javax.persistence.TypedQuery;

import br.com.rpires.dao.generic.GenericDAO;
import br.com.rpires.domain.Carro;

@Stateless
public class CarroDAO extends GenericDAO<Carro, Long> implements ICarroDAO {

	public CarroDAO() {
		super(Carro.class);
	}

	@Override
	public List<Carro> buscarComRelacionamentos() {
		TypedQuery<Carro> query = entityManager.createNamedQuery("Carro.buscarComRelacionamentos", Carro.class);
		return query.getResultList();
	}
}
