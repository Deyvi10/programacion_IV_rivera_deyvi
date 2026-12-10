package com.ute.componentes.models

data class Contacto_mp(
    val id:       Int,
    val nombre:   String,
    val email:    String,
    val telefono: String,
    val favorito: Boolean = false
)

// Lista de muestra — proveedores para control de inventario (la usamos en todos los pasos)
val contactosDeMuestra_mp = listOf(
    Contacto_mp(1, "Ana García",    "ana@proveedor.com",    "+593 99 111 2222", favorito = true),
    Contacto_mp(2, "Luis Martínez", "luis@proveedor.com",   "+593 99 333 4444"),
    Contacto_mp(3, "María López",   "maria@proveedor.com",  "+593 99 555 6666", favorito = true),
    Contacto_mp(4, "Carlos Ruiz",   "carlos@proveedor.com", "+593 99 777 8888"),
    Contacto_mp(5, "Sofía Torres",  "sofia@proveedor.com",  "+593 99 999 0000"),
    Contacto_mp(6, "Pedro Mora",    "pedro@proveedor.com",  "+593 98 111 2222"),
    Contacto_mp(7, "Elena Vega",    "elena@proveedor.com",  "+593 98 333 4444", favorito = true),
    Contacto_mp(8, "Diego Paz",     "diego@proveedor.com",  "+593 98 555 6666"),
)
