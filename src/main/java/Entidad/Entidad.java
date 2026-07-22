package Entidad;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;


@Entity
@Table(name = "entidad")
public class Entidad {
        @Id
        @SequenceGenerator(name = "entidad_sequence", sequenceName = "entidad_sequence", allocationSize = 1)
        @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "entidad_sequence")
        @Column(name = "id")
        private Integer id;

        
}
