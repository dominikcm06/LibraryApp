package com.pjasoft.libraryapp.models

data class Book(
    val id: Int,
    val title: String,
    val author: String,
    val year : Int,
    val description : String,
    val image : String,
    val rating : Double,
    val pages : String,
    val audio : String,
    val language : String
)

val books = listOf(
    Book(1, "Don Quijote de la Mancha", "Miguel de Cervantes", 1605, "Aventuras de un hidalgo que cree ser caballero.", "https://m.media-amazon.com/images/I/618QN9w1zmL._AC_UF1000,1000_QL80_.jpg", 4.9, "1072", "36h 0m", "Español"),
    Book(2, "Cien años de soledad", "Gabriel García Márquez", 1967, "Saga familiar en Macondo, realismo mágico puro.", "https://m.media-amazon.com/images/I/81AW0L0sgpL._SL1500_.jpg", 4.8, "417", "18h 0m", "Español"),
    Book(3, "El nombre del viento", "Patrick Rothfuss", 2007, "Crónica épica de Kvothe, músico y mago legendario.", "https://m.media-amazon.com/images/I/81vpsIs58WL._AC_UF1000,1000_QL80_.jpg", 4.6, "872", "27h 55m", "Español"),
    Book(4, "Sapiens", "Yuval Noah Harari", 2011, "Historia de la humanidad desde la evolución hasta hoy.", "https://tse1.mm.bing.net/th/id/OIP.Wdw8knp_mCAsj_Y4hZ4MQwHaLX?rs=1&pid=ImgDetMain&o=7&rm=3", 4.7, "496", "15h 17m", "Español"),
    Book(5, "La sombra del viento", "Carlos Ruiz Zafón", 2001, "Misterio literario en la Barcelona de posguerra.", "https://m.media-amazon.com/images/I/913DdP7RflL._AC_UF1000,1000_QL80_.jpg", 4.7, "576", "17h 45m", "Español"),
    Book(6, "Fahrenheit 451", "Ray Bradbury", 1953, "Sociedad donde los libros están prohibidos y quemados.", "https://m.media-amazon.com/images/I/71OFqSRFDgL._AC_UF1000,1000_QL80_.jpg", 4.5, "249", "5h 1m", "Español"),
    Book(7, "Los pilares de la Tierra", "Ken Follett", 1989, "Construcción de una catedral en la Edad Media.", "https://m.media-amazon.com/images/I/91zbi9M+mKL._AC_UF1000,1000_QL80_.jpg", 4.8, "1040", "40h 55m", "Español"),
    Book(8, "El psicoanalista", "John Katzenbach", 2002, "Thriller psicológico sobre un doctor perseguido.", "https://images-na.ssl-images-amazon.com/images/I/81ZLwAwVwBL.jpg", 4.6, "464", "15h 30m", "Español"),
    Book(9, "La psicología del dinero", "Morgan Housel", 2020, "Lecciones atemporales sobre la riqueza, la codicia y la felicidad.", "https://m.media-amazon.com/images/I/71g2ednj0JL._AC_UF1000,1000_QL80_.jpg", 4.7, "256", "5h 48m", "Español"),
    Book(10, "1984", "George Orwell", 1949, "Distopía sobre vigilancia y control totalitario.", "https://m.media-amazon.com/images/I/71kxa1-0mfL.jpg", 4.7, "328", "11h 22m", "Español")
)
