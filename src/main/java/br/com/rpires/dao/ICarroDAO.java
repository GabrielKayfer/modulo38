package br.com.rpires.dao;

import java.util.List;

import br.com.rpires.dao.generic.IGenericDAO;
import br.com.rpires.domain.Carro;

public interface ICarroDAO extends IGenericDAO<Carro, Long> {

	List<Carro> buscarComRelacionamentos();
}
