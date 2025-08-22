package io.quarkiverse.cxf.reproducer;

import com.cliente.intranet.services.ClientesServiceSoap;

import io.quarkiverse.cxf.annotation.CXFClient;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/Rest")
public class Rest {

    @CXFClient("consultarRestringido")
    ClientesServiceSoap consultarRestringido;

    @Path("/buscarCliente")
    @GET
    @Produces(MediaType.TEXT_PLAIN)
    public String buscarCliente() {
        return consultarRestringido.buscarCliente(null).getCliente().getApellidos();
    }

}
