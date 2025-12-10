package modelo.entity;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;


@Entity
@Table(name = "MEDICIONES_CENTRO_MET")
public class MedicionesCentroMet implements Serializable{

	/**
	 * 
	 */
	private static final long serialVersionUID = -5248118433906744073L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_CENTRO_MET")
	private MedicionesCentroMetId id;
	
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ID_CENTRO_MET", nullable = false)
	private CentrosMeteorologicos centrosMeteorologicos;
	
	private Integer dirViento;
	private Integer HRelativa;
	private Float PAtmosferica;
	private Float precip;
	private Float radSolar;
	private Float tempAmbiente;
	private Float VViento;
	private String ica;

	public MedicionesCentroMet() {
	}

	public MedicionesCentroMet(MedicionesCentroMetId id, CentrosMeteorologicos centrosMeteorologicos) {
		this.id = id;
		this.centrosMeteorologicos = centrosMeteorologicos;
	}

	public MedicionesCentroMet(MedicionesCentroMetId id, CentrosMeteorologicos centrosMeteorologicos, Integer dirViento,
			Integer HRelativa, Float PAtmosferica, Float precip, Float radSolar, Float tempAmbiente, Float VViento,
			String ica) {
		this.id = id;
		this.centrosMeteorologicos = centrosMeteorologicos;
		this.dirViento = dirViento;
		this.HRelativa = HRelativa;
		this.PAtmosferica = PAtmosferica;
		this.precip = precip;
		this.radSolar = radSolar;
		this.tempAmbiente = tempAmbiente;
		this.VViento = VViento;
		this.ica = ica;
	}

	public MedicionesCentroMetId getId() {
		return this.id;
	}

	public void setId(MedicionesCentroMetId id) {
		this.id = id;
	}

	public CentrosMeteorologicos getCentrosMeteorologicos() {
		return this.centrosMeteorologicos;
	}

	public void setCentrosMeteorologicos(CentrosMeteorologicos centrosMeteorologicos) {
		this.centrosMeteorologicos = centrosMeteorologicos;
	}

	public Integer getDirViento() {
		return this.dirViento;
	}

	public void setDirViento(Integer dirViento) {
		this.dirViento = dirViento;
	}

	public Integer getHRelativa() {
		return this.HRelativa;
	}

	public void setHRelativa(Integer HRelativa) {
		this.HRelativa = HRelativa;
	}

	public Float getPAtmosferica() {
		return this.PAtmosferica;
	}

	public void setPAtmosferica(Float PAtmosferica) {
		this.PAtmosferica = PAtmosferica;
	}

	public Float getPrecip() {
		return this.precip;
	}

	public void setPrecip(Float precip) {
		this.precip = precip;
	}

	public Float getRadSolar() {
		return this.radSolar;
	}

	public void setRadSolar(Float radSolar) {
		this.radSolar = radSolar;
	}

	public Float getTempAmbiente() {
		return this.tempAmbiente;
	}

	public void setTempAmbiente(Float tempAmbiente) {
		this.tempAmbiente = tempAmbiente;
	}

	public Float getVViento() {
		return this.VViento;
	}

	public void setVViento(Float VViento) {
		this.VViento = VViento;
	}

	public String getIca() {
		return this.ica;
	}

	public void setIca(String ica) {
		this.ica = ica;
	}

}
