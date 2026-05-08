package gm.zona_fit.modelo;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Data // Generan los metodos get/set a traves de Lombok
@NoArgsConstructor // Agrega el constructor vacio
@AllArgsConstructor // Agrega el constructor de todos los argumentos
@ToString
@EqualsAndHashCode
public class Cliente {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    private String nombre;
    private String apellido;

    @Enumerated(EnumType.STRING)
    @Column(name = "membresia")
    private TipoMembresia membresia;

}
