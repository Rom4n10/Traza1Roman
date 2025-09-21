import java.util.*;
import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString @EqualsAndHashCode
public class Empresa {
    private Long id;
    private String nombre;
    private String cuil;
    private Set<Sucursal> sucursales = new HashSet<>();

    public Empresa(String nombre, String cuil) {
        this.nombre = nombre;
        this.cuil = cuil;
    }

    public void addSucursal(Sucursal s) {
        sucursales.add(s);
    }
}