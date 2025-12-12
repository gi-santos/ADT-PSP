package AppTiempo.modelo.dao;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.Transaction;

import AppTiempo.modelo.entity.Provincias;
import AppTiempo.modelo.exception.DaoFactoryException;
import AppTiempo.modelo.util.HibernateUtil;

public class ProvinciasDao extends DaoAbstract<Provincias>{

	@Override
	public List<Provincias> getAll() throws DaoFactoryException {
		
		Transaction tx = null;
		List<Provincias> provincias = null;

        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            tx = session.beginTransaction();

            provincias = session.createQuery("SELECT nombre FROM Provincias", Provincias.class).list();

            tx.commit();
	        } catch (Exception e) {
	           new DaoFactoryException();
	        }

	        return provincias;
	}

	@Override
	public Provincias get(int id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public void insert(Provincias i) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updateDetached(Provincias i) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void updatePersistent(int id, String name) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deleteDetached(Provincias i) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void deletePersistent(int id) {
		// TODO Auto-generated method stub
		
	}

}
