
import lombok.*;
import java.util.HashSet;
import java.util.Set;

// ============ ENTIDADES GEOGRÁFICAS ============
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString @EqualsAndHashCode
public class Pais {
    private Long id;
    private String nombre;
    private Set<Provincia> provincias = new HashSet<>();

    public Pais(String nombre) {
        this.nombre = nombre;
    }

    public void addProvincia(Provincia p) {
        provincias.add(p);
    }
}