package AppTiempo.modelo.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "municipios_espacios_nat")
public class MunicipiosEspaciosNat implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -3055285978264001382L;
	
	@Id
	@Column(name = "ID_MUNICIPIO")
	private MunicipiosEspaciosNatId id;
	
    @ManyToOne
    @JoinColumn(name = "ID_ESPACIO")
	private EspaciosNaturales espaciosNaturales;
	
    @ManyToOne
    @JoinColumn(name = "ID_MUNICIPIO", insertable = false, updatable = false)
	private Municipios municipios;

	public MunicipiosEspaciosNat() {
	}

	public MunicipiosEspaciosNat(MunicipiosEspaciosNatId id, EspaciosNaturales espaciosNaturales,
			Municipios municipios) {
		this.id = id;
		this.espaciosNaturales = espaciosNaturales;
		this.municipios = municipios;
	}

	public MunicipiosEspaciosNatId getId() {
		return this.id;
	}

	public void setId(MunicipiosEspaciosNatId id) {
		this.id = id;
	}

	public EspaciosNaturales getEspaciosNaturales() {
		return this.espaciosNaturales;
	}

	public void setEspaciosNaturales(EspaciosNaturales espaciosNaturales) {
		this.espaciosNaturales = espaciosNaturales;
	}

	public Municipios getMunicipios() {
		return this.municipios;
	}

	public void setMunicipios(Municipios municipios) {
		this.municipios = municipios;
	}

}
