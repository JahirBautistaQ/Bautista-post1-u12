package com.empresa.pedidos.aplicacion;

import com.empresa.pedidos.dominio.EstadoPedido;
import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.dominio.TipoPedido;
import com.empresa.pedidos.infraestructura.persistencia.RepositorioPedidosJpa;
import org.springframework.stereotype.Service;

@Service
public class ServicioPedidos {

    private final RepositorioPedidosJpa repo;

    public ServicioPedidos(RepositorioPedidosJpa repo) {
        this.repo = repo;
    }

    /**
     * Servicio legacy con lógica mezclada.
     */
    public Pedido procesarPedido(Pedido pedido) {

        if (pedido.getTipo() == TipoPedido.ESTANDAR) {

            pedido.setCosto(pedido.getSubtotal() * 1.1);

        } else if (pedido.getTipo() == TipoPedido.EXPRESS) {

            pedido.setCosto(pedido.getSubtotal() * 1.3);

        } else if (pedido.getTipo() == TipoPedido.INTERNACIONAL) {

            pedido.setCosto(pedido.getSubtotal() * 1.5 + 25.0);

        }

        pedido.setEstado(EstadoPedido.PROCESADO);

        return repo.save(pedido);
    }

}