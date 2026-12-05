package com.saraalos.listalibros.model

// Qué es un libro y de dónde salen los libros
data class Book(
    val title: String = "",
    val author: String = "",
    var favorite: Boolean = false,
    var visible: Boolean = true,
    ) {
        companion object{ // funciones de la clase, no de un libro concreto (static)
            fun getData() : List<Book> {
                return listOf(
                    Book("El verano que mi madre tuvo los ojos verdes", "Tatiana Tibuleac"),
                    Book("La mala hija", "Pedro Martí"),
                    Book("El caso Alaska Sanders", "Joël Dicker"),
                    Book("Mi amigo Kim Jong-un", "Keum Suk Gendry-Kim"),
                    Book("La última cerilla", "Marie Vareille"),
                    Book("Proyecto Hail Mary", "Andy Weir"),
                    Book("El viento conoce mi nombre", "Isabel Allende"),
                    Book("Tokyo Vice", "Jake Adelstein"),
                    Book("María la Jabalina", "Cristina Durán"),
                    Book("La guerra de Gaza", "Joe Sacco"),
                    Book("Cadáver exquisito", "Agustina Bazterrica"),
                    Book("Intrusión", "Tana French"),
                    Book("Mujer, vida, libertad", "Marjane Satrapi"),
                    )
            }
        }
}