package quarkus.api.aplicacion.model;

import io.quarkus.hibernate.reactive.panache.PanacheEntityBase;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Perro extends PanacheEntityBase {

    @Id
    public Long id;
    public String nombre;
    public String edad;

    public Perro() {}

    public Perro(Long id, String nombre, String edad) {
        this.id = id;
        this.nombre = nombre;
        this.edad = edad;
    }
}
