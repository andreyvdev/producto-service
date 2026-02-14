package pe.edu.cibertec.producto_service.remote;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "proveedor-service")
public interface ProveedorRemoteService {
    @GetMapping("/api-rest/v1/proveedores-mensaje")
    String obtenerMensaje();
}
