import lombok.*;
import java.util.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "pais")
public class Provincia {
    private Long id;
    private String nombre;
    private Pais pais;
    private Set<Localidad> localidades = new HashSet<>();

    public Provincia(String nombre, Pais pais) {
        this.nombre = nombre;
        this.pais = pais;
        pais.addProvincia(this);
    }

    public void addLocalidad(Localidad l) {
        localidades.add(l);
    }
}