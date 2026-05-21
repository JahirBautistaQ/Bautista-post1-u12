package com.empresa.pedidos.aplicacion;

import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoFactory;
import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.eventos.PedidoProcesadoEvent;
import com.empresa.pedidos.infraestructura.persistencia.RepositorioPedidosJpa;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

@Service
public class ServicioPedidos {

    private final ProcesadorPedidoFactory factory;
    private final RepositorioPedidosJpa repo;
    private final ApplicationEventPublisher publisher;

    public ServicioPedidos(
            ProcesadorPedidoFactory factory,
            RepositorioPedidosJpa repo,
            ApplicationEventPublisher publisher
    ) {

        this.factory = factory;
        this.repo = repo;
        this.publisher = publisher;

    }

    /**
     * Procesa el pedido usando Strategy + Factory.
     * Luego publica un evento Observer.
     */
    public Pedido procesarPedido(Pedido pedido) {

        factory.obtener(
                pedido.getTipo()
        ).procesar(pedido);

        Pedido guardado = repo.save(pedido);

        publisher.publishEvent(
                new PedidoProcesadoEvent(guardado)
        );

        return guardado;

    }

}