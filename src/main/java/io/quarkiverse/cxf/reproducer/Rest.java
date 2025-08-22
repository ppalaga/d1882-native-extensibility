package io.quarkiverse.cxf.reproducer;

import com.cliente.intranet.services.ClientesServiceSoap;

import io.quarkiverse.cxf.annotation.CXFClient;
import io.quarkus.runtime.annotations.RegisterForReflection;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/Rest")
@RegisterForReflection(classNames = {"com.ibm.wsdl.extensions.http.HTTPBindingImpl", "com.ibm.wsdl.extensions.http.HTTPAddressImpl"})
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
