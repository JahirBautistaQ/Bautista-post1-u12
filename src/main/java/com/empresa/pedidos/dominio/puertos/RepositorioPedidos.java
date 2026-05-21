package com.empresa.pedidos.dominio.puertos;

import com.empresa.pedidos.dominio.Pedido;

import java.util.Optional;

/**
 * Puerto de persistencia para pedidos.
 */
public interface RepositorioPedidos {

    Pedido guardar(Pedido pedido);

    Optional<Pedido> buscarPorId(Long id);

}