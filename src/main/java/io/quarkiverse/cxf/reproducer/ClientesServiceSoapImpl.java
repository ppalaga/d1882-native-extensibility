package io.quarkiverse.cxf.reproducer;

import com.cliente.intranet.services.BaseRequest;
import com.cliente.intranet.services.CiudadesResponse;
import com.cliente.intranet.services.ClienteInfo;
import com.cliente.intranet.services.ClienteRepresentanteResponse;
import com.cliente.intranet.services.ClienteRequest;
import com.cliente.intranet.services.ClienteResponse;
import com.cliente.intranet.services.ClientesRequest;
import com.cliente.intranet.services.ClientesResponse;
import com.cliente.intranet.services.ClientesServiceSoap;
import com.cliente.intranet.services.DefraudadorResponse;
import com.cliente.intranet.services.ProductoIdRequest;
import com.cliente.intranet.services.ProductosRequest;
import com.cliente.intranet.services.ProductosResponse;
import com.cliente.intranet.services.RestringidoResponse;
import com.cliente.intranet.services.ResultadoResponse;

import jakarta.jws.WebService;

@WebService(serviceName = "ClientesService", targetNamespace = "http://intranet.cliente.com/services/"
, wsdlLocation = "wsdl/ClientesService.wsdl"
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

    @Override
    public CiudadesResponse obtenerCiudades(BaseRequest request) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ClientesResponse buscarClientes(ClientesRequest request) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ProductosResponse buscarProductos(ProductosRequest request) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ResultadoResponse verificarProductoExiste(ProductoIdRequest request) {
        throw new UnsupportedOperationException();
    }

    @Override
    public ClienteRepresentanteResponse buscarRepresentante(ClienteRequest request) {
        throw new UnsupportedOperationException();
    }

    @Override
    public RestringidoResponse verificarRestringido(ClienteRequest request) {
        throw new UnsupportedOperationException();
    }

    @Override
    public DefraudadorResponse verificarDefraudador(ClienteRequest request) {
        throw new UnsupportedOperationException();
    }
}
