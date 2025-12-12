package AppTiempo.modelo.entity;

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
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "municipios")
public class Municipios implements Serializable {

	/**
	 * 
	 */
	private static final long serialVersionUID = -3097575674467927790L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_MUNICIPIO")
	private Integer idMunicipio;
	
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_PROVINCIA", nullable = false)
	private Provincias provincias;
    
	private String nombre;
	private String descripcion;
	private Integer codMunicipio;

	 @OneToMany(mappedBy = "municipios", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<MunicipiosEspaciosNat> municipiosEspaciosNats = new HashSet<>(0);
	 @OneToMany(mappedBy = "municipios", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<CentrosMeteorologicos> centrosMeteorologicoses = new HashSet<>(0);

	public Municipios() {
	}

	public Municipios(Provincias provincias, String nombre, String descripcion, Integer codMunicipio,
			Set<MunicipiosEspaciosNat> municipiosEspaciosNats, Set<CentrosMeteorologicos> centrosMeteorologicoses) {
		this.provincias = provincias;
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.codMunicipio = codMunicipio;
		this.municipiosEspaciosNats = municipiosEspaciosNats;
		this.centrosMeteorologicoses = centrosMeteorologicoses;
	}

	public Integer getIdMunicipio() {
		return this.idMunicipio;
	}

	public void setIdMunicipio(Integer idMunicipio) {
		this.idMunicipio = idMunicipio;
	}

	public Provincias getProvincias() {
		return this.provincias;
	}

	public void setProvincias(Provincias provincias) {
		this.provincias = provincias;
	}

	public String getNombre() {
		return this.nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getDescripcion() {
		return this.descripcion;
	}

	public void setDescripcion(String descripcion) {
		this.descripcion = descripcion;
	}

	public Integer getCodMunicipio() {
		return this.codMunicipio;
	}

	public void setCodMunicipio(Integer codMunicipio) {
		this.codMunicipio = codMunicipio;
	}

	public Set<MunicipiosEspaciosNat> getMunicipiosEspaciosNats() {
		return this.municipiosEspaciosNats;
	}

	public void setMunicipiosEspaciosNats(Set<MunicipiosEspaciosNat> municipiosEspaciosNats) {
		this.municipiosEspaciosNats = municipiosEspaciosNats;
	}

	public Set<CentrosMeteorologicos> getCentrosMeteorologicoses() {
		return this.centrosMeteorologicoses;
	}

	public void setCentrosMeteorologicoses(Set<CentrosMeteorologicos> centrosMeteorologicoses) {
		this.centrosMeteorologicoses = centrosMeteorologicoses;
	}

	@Override
	public String toString() {
		return nombre;
	}

}
