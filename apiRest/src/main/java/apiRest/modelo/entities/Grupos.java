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
public class Grupos implements Serializable {

	private static final long serialVersionUID = -1762188230609543204L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_GRUPO")
	private int id;
	
	@Column(name = "NOMBE")
	private String nombre; 
	@Column(name = "FECHA")
	private String fecha;
	
	@OneToMany(mappedBy = "grupo", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Canciones> canciones = new HashSet<>();

	public Grupos() {
		super();
	}

	public Grupos(int id, String nombre, String fecha, Set<Canciones> canciones) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.fecha = fecha;
		this.canciones = canciones;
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

	public Set<Canciones> getCanciones() {
		return canciones;
	}

	public void setCanciones(Set<Canciones> canciones) {
		this.canciones = canciones;
	}

	public static long getSerialversionuid() {
		return serialVersionUID;
	}

	@Override
	public int hashCode() {
		return Objects.hash(canciones, fecha, id, nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Grupos other = (Grupos) obj;
		return Objects.equals(canciones, other.canciones) && Objects.equals(fecha, other.fecha) && id == other.id
				&& Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "Grupos [id=" + id + ", nombre=" + nombre + ", fecha=" + fecha + ", canciones=" + canciones + "]";
	}

	
}
