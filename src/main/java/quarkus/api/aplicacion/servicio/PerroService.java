package quarkus.api.aplicacion.servicio;

import java.util.List;

import io.smallrye.mutiny.Uni;
import jakarta.enterprise.context.ApplicationScoped;
import quarkus.api.aplicacion.model.Perro;

@ApplicationScoped
public class PerroService {

    public Uni<List<Perro>> listarTodos() {
        return Perro.listAll();
    }

    public Uni<Perro> buscarPorId(Long id) {
        return Perro.findById(id);
    }

    public Uni<Void> eliminar(Long id) {
        return Perro.deleteById(id).replaceWithVoid();
    }

    public Uni<Perro> guardar(Perro perro) {
        return perro.persist().replaceWith(perro);
    }
}

