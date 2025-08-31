package libros

fun main() {
    println("=== Demo Libros Básico ===")

    val libro = Libro("Kotlin Básico", 150)
    libro.info()

    val revista = Revista("Ciencia Hoy", 60)
    revista.info()

    val periodico = Periodico()
    val comic = Comic()

    println("Categoría: ${periodico.categoria}")
    periodico.leer()

    println("Categoría: ${comic.categoria}")
    comic.leer()
}
