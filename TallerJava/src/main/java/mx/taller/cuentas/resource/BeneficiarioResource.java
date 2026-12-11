package mx.taller.cuentas.resource;

import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.PathParam; // ✅ Corregido aquí
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import mx.taller.cuentas.model.Beneficiario;
import mx.taller.cuentas.service.BeneficiarioService;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.util.List;

@Component
@Path("/beneficiarios")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BeneficiarioResource {

    private final BeneficiarioService beneficiarioService;

    public BeneficiarioResource(BeneficiarioService beneficiarioService) {
        this.beneficiarioService = beneficiarioService;
    }

    @GET
    public List<Beneficiario> listar() {
        return beneficiarioService.listar();
    }

    @GET
    @Path("/{id}")
    public Response consultar(@PathParam("id") Long id) {
        return Response.ok(beneficiarioService.buscarPorId(id)).build();
    }

    @POST
    public Response crear(Beneficiario beneficiario) {
        Beneficiario nuevoBeneficiario = beneficiarioService.crear(beneficiario);
        return Response.created(URI.create("/beneficiarios/" + nuevoBeneficiario.getId()))
                       .entity(nuevoBeneficiario)
                       .build();
    }

    @PUT
    @Path("/{id}")
    public Response actualizar(@PathParam("id") Long id, Beneficiario beneficiario) {
        Beneficiario beneficiarioActualizado = beneficiarioService.actualizar(id, beneficiario);
        return Response.ok(beneficiarioActualizado).build();
    }

    @DELETE
    @Path("{id}")
    public Response cerrar(@PathParam("id") Long id) {
        beneficiarioService.cerrar(id);
        return Response.noContent().build();
    }
}
