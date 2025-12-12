package AppTiempo.modelo.dao;

import java.util.List;

import AppTiempo.modelo.exception.DaoFactoryException;

public abstract class DaoAbstract <I> {


	public abstract List <I> getAll () throws DaoFactoryException;
	
	public abstract I get (int id);
	
	public abstract void insert (I i);
	
	public abstract void updateDetached (I i);
	
	public abstract void updatePersistent(int id, String name);
	
	public abstract void deleteDetached (I i);
	
	public abstract void deletePersistent(int id);
}
