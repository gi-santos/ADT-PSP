package modelo;

import modelo.dao.DaoAbstract;
import modelo.dao.MunicipiosDao;
import modelo.dao.ProvinciasDao;
import modelo.exception.DaoFactoryException;


public class DaoFactory {

	// AÑADIR LOS OTROS DAO

	public static final String DAO_PROVINCIA = "daoProvincia";
	public static final String DAO_MUNICIPIO = "daoMunicipio";

	/**
	 * 
	 * Generates and returns a new DAO of the chosen type
	 * 
	 * 
	 * 
	 * @param type
	 * 
	 * @return The selected DAO
	 * 
	 * @throws DaoFactoryException if a wrong type is chosen
	 * 
	 */

	public DaoAbstract<?> getDao(String type) throws DaoFactoryException {

		DaoAbstract<?> ret = null;

		switch (type) {

		case DAO_PROVINCIA:

			ret = new ProvinciasDao();

			break;

		case DAO_MUNICIPIO:

			ret = new MunicipiosDao();

			break;
			

		default:

			throw new DaoFactoryException();

		}

		return ret;

	}

}