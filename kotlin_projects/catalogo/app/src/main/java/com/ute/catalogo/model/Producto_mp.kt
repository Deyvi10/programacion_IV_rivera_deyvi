package com.ute.catalogo.model

// Artículo de inventario local — usado en los pasos 1 al 4 (control de inventario)
data class Producto_mp(
    val id:        Int,
    val nombre:    String,
    val precio:    Double,
    val categoria: String,
    val stock:     Int,
    val activo:    Boolean = true
)

// Artículo de la API — mapea el JSON de los pasos 5 y 6
data class ProductoApi_mp(
    val id:            Int,
    val name:          String,
    val slug:          String,
    val price:         String,
    val stock:         Int,
    val is_active:     Boolean,
    val url_image:     String,
    val category_name: String
)

data class PaginatedResponse_mp(
    val count:    Int,
    val next:     String?,
    val previous: String?,
    val results:  List<ProductoApi_mp>
)

// Datos locales de muestra para los primeros pasos — control de inventario
val productosDeMuestra_mp = listOf(
    Producto_mp(1, "Tornillos M8 x 50mm",     12.50,  "Ferretería", 150),
    Producto_mp(2, "Guantes de seguridad",     8.99,  "EPP",         75),
    Producto_mp(3, "Taladro percutor",       189.99,  "Herramientas", 12, activo = false),
    Producto_mp(4, "Casco industrial",         25.00,  "EPP",         40),
    Producto_mp(5, "Cinta aislante 3M",         3.50,  "Eléctrico",  200),
    Producto_mp(6, "Marcador permanente",       1.25,  "Oficina",    300),
    Producto_mp(7, "Lubricante industrial",    18.75,  "Mantenimiento", 35),
    Producto_mp(8, "Caja organizadora",        14.99,  "Almacenamiento", 60),
)
