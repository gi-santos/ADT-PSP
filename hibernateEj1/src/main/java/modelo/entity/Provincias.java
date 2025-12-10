package modelo.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "PROVINCIAS")
public class Provincias implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = 5806432900452491169L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_PROVINCIA")
	private int idProvincia;

	private String nombre;
	
	 @OneToMany(mappedBy = "provincias", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Municipios> municipioses = new HashSet<>(0);

	public Provincias() {
	}

	public Provincias(int idProvincia) {
		this.idProvincia = idProvincia;
	}

	public Provincias(int idProvincia, String nombre, Set<Municipios> municipioses) {
		this.idProvincia = idProvincia;
		this.nombre = nombre;
		this.municipioses = municipioses;
	}

	public int getIdProvincia() {
		return this.idProvincia;
	}

	public void setIdProvincia(int idProvincia) {
		this.idProvincia = idProvincia;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Set<Municipios> getMunicipioses() {
		return this.municipioses;
	}

	public void setMunicipioses(Set<Municipios> municipioses) {
		this.municipioses = municipioses;
	}

	@Override
	public String toString() {
		return nombre;
	}

}
