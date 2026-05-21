package com.empresa.pedidos.adaptadores.facade;

import com.empresa.pedidos.adaptadores.procesadores.ProcesadorPedidoFactory;
import com.empresa.pedidos.dominio.Pedido;
import com.empresa.pedidos.eventos.PedidoProcesadoEvent;
import com.empresa.pedidos.infraestructura.persistencia.RepositorioPedidosJpa;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.Optional;

/**
 * Fachada que centraliza las operaciones de pedidos.
 */
@Service
public class FachadaPedidos {

    private final ProcesadorPedidoFactory factory;
    private final RepositorioPedidosJpa repositorio;
    private final ApplicationEventPublisher publisher;

    public FachadaPedidos(
            ProcesadorPedidoFactory factory,
            RepositorioPedidosJpa repositorio,
            ApplicationEventPublisher publisher
    ) {

        this.factory = factory;
        this.repositorio = repositorio;
        this.publisher = publisher;

    }

    /**
     * Crea y procesa un pedido.
     */
    public Pedido crearPedido(Pedido pedido) {

        factory.obtener(
                pedido.getTipo()
        ).procesar(pedido);

        Pedido guardado = repositorio.save(pedido);

        publisher.publishEvent(
                new PedidoProcesadoEvent(guardado)
        );

        return guardado;

    }

    /**
     * Busca un pedido por ID.
     */
    public Optional<Pedido> buscarPorId(Long id) {

        return repositorio.findById(id);

    }

}