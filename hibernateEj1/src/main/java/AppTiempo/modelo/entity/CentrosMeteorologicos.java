package AppTiempo.modelo.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "centros_meteorologicos")
public class CentrosMeteorologicos implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = 8291937722269519361L;
	
	@Id
	@Column(name = "ID_CENTRO_MET")
	private Integer idCentroMet;
	
	@ManyToOne   // Relación muchos a uno
    @JoinColumn(name = "ID_MUNICIPIO")  // Clave foránea en la tabla usuario
	private Municipios municipios;
	
	@OneToMany   // Relación muchos a uno
    @JoinColumn(name = "ID_CENTRO_MET")  // Clave foránea en la tabla usuario
	private Set<MedicionesCentroMet> medicionesCentroMets = new HashSet<>(0);
	
	
	private String nombre;
	private String direccion;
	private Double latitud;
	private Double longitud;
	private String url;
	private String hash;


	public CentrosMeteorologicos() {
	}

	public CentrosMeteorologicos(Municipios municipios, String nombre, String direccion, Double latitud,
			Double longitud, String url, String hash, Set<MedicionesCentroMet> medicionesCentroMets) {
		this.municipios = municipios;
		this.nombre = nombre;
		this.direccion = direccion;
		this.latitud = latitud;
		this.longitud = longitud;
		this.url = url;
		this.hash = hash;
		this.medicionesCentroMets = medicionesCentroMets;
	}

	public Integer getIdCentroMet() {
		return this.idCentroMet;
	}

	public void setIdCentroMet(Integer idCentroMet) {
		this.idCentroMet = idCentroMet;
	}

	public Municipios getMunicipios() {
		return this.municipios;
	}

	public void setMunicipios(Municipios municipios) {
		this.municipios = municipios;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDireccion() {
		return this.direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public Double getLatitud() {
		return this.latitud;
	}

	public void setLatitud(Double latitud) {
		this.latitud = latitud;
	}

	public Double getLongitud() {
		return this.longitud;
	}

	public void setLongitud(Double longitud) {
		this.longitud = longitud;
	}

	public String getUrl() {
		return this.url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public String getHash() {
		return this.hash;
	}

	public void setHash(String hash) {
		this.hash = hash;
	}

	public Set<MedicionesCentroMet> getMedicionesCentroMets() {
		return this.medicionesCentroMets;
	}

	public void setMedicionesCentroMets(Set<MedicionesCentroMet> medicionesCentroMets) {
		this.medicionesCentroMets = medicionesCentroMets;
	}

}
