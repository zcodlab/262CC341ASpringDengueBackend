package isw.denguebackend.model;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "casos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Casos {
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Id
    Long id;
    String enfermedad;
    Long idDepartamento;
    int anio;
    String clasificacion; //CONFIRMADO o PROBABLE
    String sexo;
    String cursoVida;
    boolean gestante;
    String condicion;
    int semana;
}
