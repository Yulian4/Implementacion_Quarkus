package quarkus.api.aplicacion.controller;

import java.util.List;

import io.smallrye.mutiny.Uni;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import quarkus.api.aplicacion.model.Perro;
import quarkus.api.aplicacion.servicio.PerroService;

@Path("/perros")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class PerroController {

    @Inject
    PerroService perroService;

    @GET
    public Uni<List<Perro>> listar() {
        return perroService.listarTodos();
    }

    @GET
    @Path("/{id}")
    public Uni<Perro> buscarPorId(@PathParam("id") Long id) {
        return perroService.buscarPorId(id);
    }

    @POST
    public Uni<Perro> guardar(Perro perro) {
        return perroService.guardar(perro);
    }

    @DELETE
    @Path("/{id}")
    public Uni<Void> eliminar(@PathParam("id") Long id) {
        return perroService.eliminar(id);
    }
}

