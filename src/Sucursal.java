import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "domicilio")
public class Sucursal {
    private Long id;
    private String nombre;
    private Domicilio domicilio;

    public String getDireccionCompleta() {
        return domicilio.getDireccion() + " - " +
                domicilio.getLocalidad().getNombre();
    }
}