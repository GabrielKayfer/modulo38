package br.com.rpires.dao.generic;

import java.io.Serializable;
import java.util.Collection;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import br.com.rpires.domain.Persistente;
import br.com.rpires.exceptions.DAOException;
import br.com.rpires.exceptions.MaisDeUmRegistroException;
import br.com.rpires.exceptions.TableException;
import br.com.rpires.exceptions.TipoChaveNaoEncontradaException;

public class GenericDAO<T extends Persistente, E extends Serializable> implements IGenericDAO<T, E> {

	protected Class<T> persistenteClass;

	@PersistenceContext
	protected EntityManager entityManager;

	public GenericDAO(Class<T> persistenteClass) {
		this.persistenteClass = persistenteClass;
	}

	@Override
	public T cadastrar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
		entityManager.persist(entity);
		return entity;
	}

	@Override
	public void excluir(T entity) throws DAOException {
		if (entityManager.contains(entity)) {
			entityManager.remove(entity);
			return;
		}
		T managedEntity = entityManager.find(this.persistenteClass, entity.getId());
		if (managedEntity != null) {
			entityManager.remove(managedEntity);
		}
	}

	@Override
	public T alterar(T entity) throws TipoChaveNaoEncontradaException, DAOException {
		return entityManager.merge(entity);
	}

	@Override
	public T consultar(E valor) throws MaisDeUmRegistroException, TableException, DAOException {
		return entityManager.find(this.persistenteClass, valor);
	}

	@Override
	public Collection<T> buscarTodos() throws DAOException {
		List<T> list = entityManager.createQuery(getSelectSql(), this.persistenteClass).getResultList();
		return list;
	}

	private String getSelectSql() {
		return "SELECT obj FROM " + this.persistenteClass.getSimpleName() + " obj";
	}
}
