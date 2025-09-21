import lombok.*;
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString(exclude = "localidad")
public class Domicilio {
    private Long id;
    private String direccion;
    private Localidad localidad;

    public Domicilio(String direccion, Localidad localidad) {
        this.direccion = direccion;
        this.localidad = localidad;
        localidad.addDomicilio(this);
    }
}