package AppTiempo.vista;

import java.awt.EventQueue;
import java.util.List;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;

import AppTiempo.modelo.DaoFactory;
import AppTiempo.modelo.dao.ProvinciasDao;
import AppTiempo.modelo.entity.Provincias;
import AppTiempo.modelo.exception.DaoFactoryException;

import javax.swing.JComboBox;
import javax.swing.JButton;

public class VentanaPrincipal extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JComboBox comboBoxProvincias;
	private JButton btnSeleccionarProvincia;

	/**
	 * Create the frame.
	 */
	public VentanaPrincipal() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 808, 645);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		comboBoxProvincias = new JComboBox();
		comboBoxProvincias.setBounds(106, 73, 252, 37);
		contentPane.add(comboBoxProvincias);

		btnSeleccionarProvincia = new JButton("New button");
		btnSeleccionarProvincia.setBounds(422, 80, 189, 23);
		contentPane.add(btnSeleccionarProvincia);

		try {
			setProvincias();
		} catch (DaoFactoryException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void setProvincias() throws DaoFactoryException {
		DaoFactory daoFactory = new DaoFactory();
		ProvinciasDao p = (ProvinciasDao) daoFactory.getDao(DaoFactory.DAO_PROVINCIA);
		List<Provincias> lista = p.getAll();
		System.out.println(lista);
		if (lista != null && !lista.isEmpty()) {
			for (Provincias provincia : lista) {
				comboBoxProvincias.addItem(provincia);
			}
		}

	}
}
