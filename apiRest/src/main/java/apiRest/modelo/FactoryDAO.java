package apiRest.modelo;

import apiRest.modelo.dao.AbstractDAO;
import apiRest.modelo.dao.CancionesDAO;
import apiRest.modelo.dao.GruposDAO;
import apiRest.modelo.dao.ListasDAO;
import apiRest.modelo.dao.UsuariosDAO;
import apiRest.modelo.exceptions.ApiRestException;

	public class FactoryDAO {
		
		//AÑADIR LOS OTROS DAO
		public static final String DAO_USUARIOS = "daoUsuarios";
		public static final String DAO_LISTAS = "daoListas";
		public static final String DAO_CANCIONES = "daoCanciones";
		public static final String DAO_GRUPOS = "daoGrupos";

		/**
		 * Generates and returns a new DAO of the chosen type
		 * 
		 * @param type
		 * @return The selected DAO
		 * @throws DaoFactoryException if a wrong type is chosen
		 */
		public AbstractDAO<?> getDao(String type) throws ApiRestException {
			AbstractDAO<?> ret = null;

			switch (type) {
			case DAO_USUARIOS:
				ret = new UsuariosDAO();
				break;
			case DAO_LISTAS:
				ret = new ListasDAO();
				break;
			case DAO_CANCIONES:
				ret = new CancionesDAO();
				break;
			case DAO_GRUPOS:
				ret = new GruposDAO();
				break;
			default:
				throw new ApiRestException();
			}

			return ret;
		}
	}


