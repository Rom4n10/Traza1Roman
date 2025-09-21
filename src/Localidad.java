import lombok.*;
import java.util.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString @EqualsAndHashCode
public class Localidad {
    private Long id;
    private String nombre;
    private Provincia provincia;
    private Set<Domicilio> domicilios = new HashSet<>();

    public Localidad(String nombre, Provincia provincia) {
        this.nombre = nombre;
        this.provincia = provincia;
        provincia.addLocalidad(this);
    }

    public void addDomicilio(Domicilio d) {
        domicilios.add(d);
    }
}