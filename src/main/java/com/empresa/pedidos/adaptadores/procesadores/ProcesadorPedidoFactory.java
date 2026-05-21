package com.empresa.pedidos.adaptadores.procesadores;

import com.empresa.pedidos.dominio.TipoPedido;
import com.empresa.pedidos.dominio.puertos.ProcesadorPedido;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * Factory Pattern:
 * Encapsula la selección dinámica de estrategias.
 */
@Component
public class ProcesadorPedidoFactory {

    private final Map<TipoPedido, ProcesadorPedido> procesadores;

    public ProcesadorPedidoFactory(List<ProcesadorPedido> lista) {

        this.procesadores = lista.stream().collect(
                Collectors.toMap(
                        ProcesadorPedido::getTipo,
                        Function.identity()
                )
        );

    }

    /**
     * Obtiene el procesador según el tipo de pedido.
     */
    public ProcesadorPedido obtener(TipoPedido tipo) {

        return Optional.ofNullable(
                procesadores.get(tipo)
        ).orElseThrow(() ->
                new IllegalArgumentException(
                        "Tipo de pedido no soportado: " + tipo
                )
        );

    }

}