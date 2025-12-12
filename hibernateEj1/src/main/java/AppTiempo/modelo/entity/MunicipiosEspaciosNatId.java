package AppTiempo.modelo.entity;

import java.io.Serializable;
import java.util.Objects;

import jakarta.persistence.*;

public class MunicipiosEspaciosNatId implements Serializable {

	private static final long serialVersionUID = 6233190185580204995L;

	@Entity
	@Table(name = "municipios_espacios_nat")
	@IdClass(MunicipiosEspaciosNatId.class)
	public class MunicipiosEspaciosNat implements Serializable {

		/**
		 * 
		 */
		private static final long serialVersionUID = 6921612113059738910L;

		@Id
		@Column(name = "ID_ESPACIO")
		private int idEspacio;

		@Id
		@Column(name = "ID_MUNICIPIO")
		private int idMunicipio;

		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "ID_ESPACIO", insertable = false, updatable = false)
		private EspaciosNaturales espacioNatural; // ← atributo que mappedBy necesita

		@ManyToOne(fetch = FetchType.LAZY)
		@JoinColumn(name = "ID_MUNICIPIO", insertable = false, updatable = false)
		private Municipios municipio; // ← referencia al municipio

		public MunicipiosEspaciosNat() {
			super();
		}

		public MunicipiosEspaciosNat(int idEspacio, int idMunicipio, EspaciosNaturales espacioNatural,
				Municipios municipio) {
			super();
			this.idEspacio = idEspacio;
			this.idMunicipio = idMunicipio;
			this.espacioNatural = espacioNatural;
			this.municipio = municipio;
		}

		public int getIdEspacio() {
			return idEspacio;
		}

		public void setIdEspacio(int idEspacio) {
			this.idEspacio = idEspacio;
		}

		public int getIdMunicipio() {
			return idMunicipio;
		}

		public void setIdMunicipio(int idMunicipio) {
			this.idMunicipio = idMunicipio;
		}

		public EspaciosNaturales getEspacioNatural() {
			return espacioNatural;
		}

		public void setEspacioNatural(EspaciosNaturales espacioNatural) {
			this.espacioNatural = espacioNatural;
		}

		public Municipios getMunicipio() {
			return municipio;
		}

		public void setMunicipio(Municipios municipio) {
			this.municipio = municipio;
		}

		@Override
		public int hashCode() {
			final int prime = 31;
			int result = 1;
			result = prime * result + getEnclosingInstance().hashCode();
			result = prime * result + Objects.hash(espacioNatural, idEspacio, idMunicipio, municipio);
			return result;
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			MunicipiosEspaciosNat other = (MunicipiosEspaciosNat) obj;
			if (!getEnclosingInstance().equals(other.getEnclosingInstance()))
				return false;
			return Objects.equals(espacioNatural, other.espacioNatural) && idEspacio == other.idEspacio
					&& idMunicipio == other.idMunicipio && Objects.equals(municipio, other.municipio);
		}

		private MunicipiosEspaciosNatId getEnclosingInstance() {
			return MunicipiosEspaciosNatId.this;
		}

		@Override
		public String toString() {
			return "MunicipiosEspaciosNat [idEspacio=" + idEspacio + ", idMunicipio=" + idMunicipio
					+ ", espacioNatural=" + espacioNatural + ", municipio=" + municipio + "]";
		}
		
		
	}
}
