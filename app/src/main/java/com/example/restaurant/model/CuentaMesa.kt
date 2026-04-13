package com.example.restaurant.model

class CuentaMesa {
    private val items: MutableList<ItemMesa> = mutableListOf()
        fun agregarItem(itemMenu: ItemMenu, cantidad: Int) {
            items.add(ItemMesa(itemMenu, cantidad))
        }
        fun calcularTotal(): Int {
            return items.sumOf { it.calcularSubtotal() }
        }
}
