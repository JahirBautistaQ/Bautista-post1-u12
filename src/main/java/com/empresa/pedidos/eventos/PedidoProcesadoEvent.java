package com.empresa.pedidos.eventos;

import com.empresa.pedidos.dominio.Pedido;

/**
 * Evento que se publica cuando un pedido ha sido procesado.
 */
public record PedidoProcesadoEvent(Pedido pedido) {
}