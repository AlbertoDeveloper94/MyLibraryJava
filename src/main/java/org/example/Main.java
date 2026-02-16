package org.example;

import org.example.Book.Book;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Book HarryPotter = new Book("Harry Potter y la piedra filosofal","Narra la historia de un niño huérfano que descubre a los 11 años que es mago. Deja la insoportable vida con sus tíos para asistir al Colegio Hogwarts de Magia y Hechicería, donde hace amigos, aprende magia y descubre la verdad sobre la muerte de sus padres a manos del malvado Lord Voldemort. ","9788478884452", "J.K.Rowling",16.10);
        Book DonQuijote= new Book("Don Quijote de la mancha"," Narra la historia de Alonso Quijano, un hidalgo pobre que, enloquecido por leer libros de caballerías, decide convertirse en caballero andante","9788484592839 ", "Miguel De Cervantes Saavedra",47.15);
        Book Carrie = new Book("Carrie","Narra la historia de Carrietta White, una adolescente solitaria y acosada escolarmente que vive bajo el yugo de una madre fanática religiosa. Tras sufrir una cruel humillación en las duchas del instituto, Carrie descubre que posee poderes telequinéticos, desatando una terrible venganza sobrenatural durante el baile de graduación que destruye la pequeña ciudad de Chamberlain, Maine. ","8440220596", "Stephen King",16.10);
        Book LordRings = new Book("El señor de los anillos: La comunidad del anillo","narra cómo el hobbit Frodo Bolsón hereda el Anillo Único, una poderosa arma creada por Sauron para dominar la Tierra Media. Para evitar que el mal triunfe, Frodo emprende un peligroso viaje hacia Mordor con un grupo de ocho compañeros (la Comunidad) para destruir el anillo en el Monte del Destino. ","9788445000663", "J.R.R. Tolkien",9.99);
        Book Scream = new Book("Scream","es un slasher donde la adolescente Sidney Prescott es acosada por Ghostface, un asesino enmascarado que recrea escenas de películas de terror. Tras el asesinato de su madre, Sidney y sus amigos enfrentan a un psicópata que conoce sus secretos, explorando la cultura del horror y el sensacionalismo mediático. ","9798841291213", "Charles C.K.",25.28);

        System.out.println
                        ("Titulo: " + HarryPotter.GetTitleBook()+
                        "\nDescripción: " + HarryPotter.GetDescriptionBook() +
                        "\nISBN: " + HarryPotter.GetIsbnBook() +
                        "\nAutor: " + HarryPotter.GetWriterBook() +
                        "\nPrecio: " + HarryPotter.GetPriceBook());

        System.out.println(System.lineSeparator());

        System.out.println
                ("Titulo: " + DonQuijote.GetTitleBook() +
                        "\nDescripción: " + DonQuijote.GetDescriptionBook() +
                        "\nISBN: " + DonQuijote.GetIsbnBook() +
                        "\nAutor: " + DonQuijote.GetWriterBook() +
                        "\nPrecio: " + DonQuijote.GetPriceBook());

        System.out.println(System.lineSeparator());

        System.out.println
                ("Titulo: " + Carrie.GetTitleBook() +
                        "\nDescripción: " + Carrie.GetDescriptionBook() +
                        "\nISBN: " + Carrie.GetIsbnBook() +
                        "\nAutor: " + Carrie.GetWriterBook() +
                        "\nPrecio: " + Carrie.GetPriceBook());

        System.out.println(System.lineSeparator());

        System.out.println
                ("Titulo: " + LordRings.GetTitleBook() +
                        "\nDescripción: " + LordRings.GetDescriptionBook() +
                        "\nISBN: " + LordRings.GetIsbnBook() +
                        "\nAutor: " + LordRings.GetWriterBook() +
                        "\nPrecio: " + LordRings.GetPriceBook());

        System.out.println(System.lineSeparator());

        System.out.println
                ("Titulo: " + Scream.GetTitleBook() +
                        "\nDescripción: " + Scream.GetDescriptionBook() +
                        "\nISBN: " + Scream.GetIsbnBook() +
                        "\nAutor: " + Scream.GetWriterBook() +
                        "\nPrecio: " + Scream.GetPriceBook());

        HarryPotter.SetTitleBook("Harry potter y el prisionero de Azkaban");
        HarryPotter.SetDescriptionBook("sigue a Harry en su tercer año en Hogwarts, amenazado por la fuga de Sirius Black, un peligroso seguidor de Voldemort. Con la ayuda de Remus Lupin y el uso de un giratiempo, Harry, Ron y Hermione descubren que Black es inocente, siendo el verdadero traidor Peter Pettigrew. ");
        HarryPotter.SetIsbnBook("9788498386332");
        HarryPotter.SetWriterBook("J.K. Rowling");
        HarryPotter.SetPriceBook(22.13);

        System.out.println(System.lineSeparator());

        System.out.println
                ("Titulo: " + HarryPotter.GetTitleBook()+
                        "\nDescripción: " + HarryPotter.GetDescriptionBook() +
                        "\nISBN: " + HarryPotter.GetIsbnBook() +
                        "\nAutor: " + HarryPotter.GetWriterBook() +
                        "\nPrecio: " + HarryPotter.GetPriceBook());



    }
}
