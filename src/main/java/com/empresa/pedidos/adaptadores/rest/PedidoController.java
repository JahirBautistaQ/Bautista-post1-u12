package com.empresa.pedidos.adaptadores.rest;

import com.empresa.pedidos.aplicacion.ServicioPedidos;
import com.empresa.pedidos.dominio.Pedido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final ServicioPedidos servicio;

    public PedidoController(ServicioPedidos servicio) {
        this.servicio = servicio;
    }

    @PostMapping
    public ResponseEntity<Pedido> crear(@RequestBody Pedido pedido) {

        return ResponseEntity.ok(
                servicio.procesarPedido(pedido)
        );

    }

}