package com.empresa.pedidos.adaptadores.rest;

import com.empresa.pedidos.adaptadores.facade.FachadaPedidos;
import com.empresa.pedidos.dominio.Pedido;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST de pedidos.
 */
@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    private final FachadaPedidos fachada;

    public PedidoController(FachadaPedidos fachada) {

        this.fachada = fachada;

    }

    /**
     * Endpoint para crear pedidos.
     */
    @PostMapping
    public ResponseEntity<Pedido> crear(
            @RequestBody Pedido pedido
    ) {

        return ResponseEntity.ok(
                fachada.crearPedido(pedido)
        );

    }

}