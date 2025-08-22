package io.quarkiverse.cxf.reproducer;

import com.cliente.intranet.services.ClienteInfo;
import com.cliente.intranet.services.ClienteRequest;
import com.cliente.intranet.services.ClienteResponse;
import com.cliente.intranet.services.ClientesServiceSoap;

import jakarta.jws.WebService;

@WebService(serviceName = "ClientesServiceSoap", targetNamespace = "http://intranet.cliente.com/services/"
//, wsdlLocation = "wsdl/ClientesService.wsdl"
)
public class ClientesServiceSoapImpl implements ClientesServiceSoap {

    @Override
    public ClienteResponse buscarCliente(ClienteRequest request) {
        ClienteResponse resp = new ClienteResponse();
        ClienteInfo cl = new ClienteInfo();
        cl.setApellidos("foo");
        resp.setCliente(cl );
        return resp;
    }
}
