package br.com.rpires.services.generic;

import java.io.Serializable;
import java.util.Collection;

import br.com.rpires.domain.Persistente;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.MaisDeUmRegistroException;
import br.com.rpires.exceptions.TableException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;

public interface IGenericService<T extends Persistente, E extends Serializable> {

	T cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException;

	void excluir(T entity) throws DAOException;

	T alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException;

	T consultar(E valor) throws MaisDeUmRegistroException, TableException, DAOException;

	Collection<T> buscarTodos() throws DAOException;
}
