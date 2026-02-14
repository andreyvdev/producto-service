package pe.edu.cibertec.producto_service.Controller;
import java.util.ArrayList;
import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import pe.edu.cibertec.producto_service.remote.ProveedorRemoteService;

@RestController
@RequestMapping("/api-rest/v1")
public class ProductoController {
	 private final ProveedorRemoteService proveedorRemoteService;

	    public ProductoController(ProveedorRemoteService proveedorRemoteService) {
	        this.proveedorRemoteService = proveedorRemoteService;
	    }

		//localhost:8071/api-rest/v1/productos
	    @GetMapping("/productos")
	    public ResponseEntity<List<String>> listarProductos() {
	        List<String> productos = new ArrayList<>();
	        productos.add("Laptop");
	        productos.add("Mouse");
	        productos.add("Teclado");
	        productos.add("Monitor");
	        productos.add("Impresora");
	        return ResponseEntity.ok(productos);
	    }

	  //localhost:8071/api-rest/v1/categorias
	    @GetMapping("/categorias")
	    public ResponseEntity<List<String>> listarCategorias() {
	        List<String> categorias = new ArrayList<>();
	        categorias.add("Electrodomésticos");
	        categorias.add("Hogar");
	        categorias.add("Muebles");
	        categorias.add("Tecnológico");
	        categorias.add("Otros");
	        String mensaje = proveedorRemoteService.obtenerMensaje();
	        categorias.add(mensaje);
	        return ResponseEntity.ok(categorias);
	    }

}
