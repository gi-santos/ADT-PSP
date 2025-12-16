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
@Table(name = "listas")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Listas implements Serializable {

	
	private static final long serialVersionUID = 2101892947624332787L;
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ID_LISTA")
	private int id;
	
	@Column(name = "NOMBE")
	private String nombre; 
	@Column(name = "GENRO")
	private String genero;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ID_USUARIO")
	private Usuarios usuario;
	
	@OneToMany(mappedBy = "lista", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
	private Set<Canciones> canciones = new HashSet<>();

	public Listas() {
		super();
	}

	public Listas(int id, String nombre, String genero, Usuarios usuario, Set<Canciones> canciones) {
		super();
		this.id = id;
		this.nombre = nombre;
		this.genero = genero;
		this.usuario = usuario;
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

	public String getGenero() {
		return genero;
	}

	public void setGenero(String genero) {
		this.genero = genero;
	}

	public Usuarios getUsuario() {
		return usuario;
	}

	public void setUsuario(Usuarios usuario) {
		this.usuario = usuario;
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
		return Objects.hash(canciones, genero, id, nombre, usuario);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Listas other = (Listas) obj;
		return Objects.equals(canciones, other.canciones) && Objects.equals(genero, other.genero) && id == other.id
				&& Objects.equals(nombre, other.nombre) && Objects.equals(usuario, other.usuario);
	}

	@Override
	public String toString() {
		return "Listas [id=" + id + ", nombre=" + nombre + ", genero=" + genero + ", usuario=" + usuario
				+ ", canciones=" + canciones + "]";
	}
	
	
	

}
