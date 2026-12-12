package com.ecomm.stock.domain.enums;

/**
 * Tipos de movimentação de estoque e seus efeitos sobre o saldo do produto.
 *
 * <ul>
 *   <li>{@link #INCREASE} — Entrada de mercadoria: aumenta o estoque físico.</li>
 *   <li>{@link #DECREASE} — Saída de unidades não reservadas: reduz o estoque físico.</li>
 *   <li>{@link #RESERVE} — Separa unidades para um pedido sem alterar o estoque físico.</li>
 *   <li>{@link #REALISE} — Libera as unidades para venda quando a reserva é cancelada ou expira.</li>
 *   <li>{@link #CONFIRM} — Confirma a venda e desconta as unidades do estoque físico e do saldo reservado.</li>
 * </ul>
 */
public enum MovementType {
    INCREASE,
    DECREASE,
    RESERVE,
    REALISE,
    CONFIRM
}
