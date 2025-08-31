package libros

open class Libro(
    open var titulo: String,
    open var paginas: Int = 100
) {

    open var grosor: Int
        get() = paginas / 50
        set(valor) { paginas = valor * 50 }

    open fun info() {
        println("Libro: \"$titulo\" con $paginas páginas (grosor: $grosor cm)")
    }
}

class Revista(titulo: String, paginas: Int) : Libro(titulo, paginas) {
    override fun info() {
        println("Revista: \"$titulo\" con $paginas páginas (grosor: $grosor cm)")
    }
}

abstract class Publicacion {
    abstract val categoria: String
}

interface AccionPublicacion {
    fun leer()
}

class Periodico : Publicacion(), AccionPublicacion {
    override val categoria: String = "Noticias"
    override fun leer() {
        println("Leyendo titulares del día")
    }
}

class Comic : Publicacion(), AccionPublicacion {
    override val categoria: String = "Entretenimiento"
    override fun leer() {
        println("Disfrutando de viñetas divertidas")
    }
}
