package br.com.rpires.service;

import java.util.List;

import br.com.rpires.domain.Carro;
import br.com.rpires.exceptions.BusinessException;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;
import br.com.rpires.services.generic.IGenericService;

public interface ICarroService extends IGenericService<Carro, Long> {

	Carro cadastrarComRegras(Carro carro) throws TipoChaveNaoEncontradaException, DAOException, BusinessException;

	List<Carro> buscarComRelacionamentos();
}
