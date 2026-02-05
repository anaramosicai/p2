package edu.comillas.icai.gitt.pat.spring.practica2;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
public class ControladorRest {
    private final Map<String, ModeloCarrito> carritos = new HashMap<>();

    @PostMapping("/api/carritos")
    @ResponseStatus(HttpStatus.CREATED)
    public ModeloCarrito crea(@RequestBody ModeloCarrito carritoNuevo) {
        carritos.put(carritoNuevo.idCarrito(), carritoNuevo);
        return carritoNuevo;
    }

    @GetMapping("/api/carritos/{idCarrito}")
    public ModeloCarrito carrito(@PathVariable String idCarrito) {
        return carritos.get(idCarrito);
    }

    @PutMapping("/api/carritos/{idCarrito}/incremento/{incremento}")
    public ModeloCarrito incrementa(@PathVariable String idCarrito,
                                     @PathVariable Integer incremento) {
        ModeloCarrito carritoActual = carritos.get(idCarrito);

        ModeloCarrito carritoIncrementado = new ModeloCarrito(
                carritoActual.idCarrito(),
                carritoActual.idArticulo(),
                carritoActual.descripcion(),
                carritoActual.unidades() + incremento,
                carritoActual.precioFinal()
        );

        carritos.put(idCarrito, carritoIncrementado);
        return carritoIncrementado;
    }

    @DeleteMapping("/api/carritos/borrar/{idCarrito}")
    public void borrar(@PathVariable String idCarrito){
        carritos.remove(idCarrito);
        return;
    }
}

