package apiRest.modelo.entities;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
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
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "canciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Canciones implements Serializable {

	private static final long serialVersionUID = 4267644044541042908L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_CANCION")
	private int id;
	
	@Column(name = "NOMBE")
	private String nombre; 
	@Column(name = "FECHA")
	private String fecha;
	@Column(name = "URL")
	private String url;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_GRUPO")
	private Grupos grupo;
	
	@OneToMany(mappedBy = "canciones", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Listas> listas = new HashSet<>();

	public Canciones() {
		super();
	}

	public Canciones(int id, String nombre, String fecha, String url, Grupos grupo, Set<Listas> listas) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.fecha = fecha;
		this.url = url;
		this.grupo = grupo;
		this.listas = listas;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getFecha() {
		return fecha;
	}

	public void setFecha(String fecha) {
		this.fecha = fecha;
	}

	public String getUrl() {
		return url;
	}

	public void setUrl(String url) {
		this.url = url;
	}

	public Grupos getGrupo() {
		return grupo;
	}

	public void setGrupo(Grupos grupo) {
		this.grupo = grupo;
	}

	public Set<Listas> getListas() {
		return listas;
	}

	public void setListas(Set<Listas> listas) {
		this.listas = listas;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		return Objects.hash(fecha, grupo, id, listas, nombre, url);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Canciones other = (Canciones) obj;
		return Objects.equals(fecha, other.fecha) && Objects.equals(grupo, other.grupo) && id == other.id
				&& Objects.equals(listas, other.listas) && Objects.equals(nombre, other.nombre)
				&& Objects.equals(url, other.url);
	}

	@Override
	public String toString() {
		return "Canciones [id=" + id + ", nombre=" + nombre + ", fecha=" + fecha + ", url=" + url + ", grupo=" + grupo
				+ ", listas=" + listas + "]";
	}

	
}
