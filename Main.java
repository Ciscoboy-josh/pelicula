public class Main {

    public static void main(String[] args){

        Pelicula It = new Pelicula();
        It.nombre = "It Capitulo Uno";
        It.género = "Terror/Misterio";
        It.año = "2017";
        It.director = "Andrés Muschietti";
        It.duración = "2h 15m";
        It.MostrarInfo();

        Pelicula It_Dos = new Pelicula();
        It_Dos.nombre = "It Capitulo Dos";
        It_Dos.género = "Terror/Misterio";
        It_Dos.año = "2019";
        It_Dos.director = "Andrés Muschietti";
        It_Dos.duración = "2h 49m";
        It_Dos.MostrarInfo();
        
        Pelicula Fast_And_Furious = new Pelicula();
        Fast_And_Furious.nombre = "Fast and Furious";
        Fast_And_Furious.género = "Acción";
        Fast_And_Furious.año = "2001";
        Fast_And_Furious.director = "Rob Cohen";
        Fast_And_Furious.duración = "1h 46m";
        Fast_And_Furious.MostrarInfo();
        
        Pelicula Matrix = new Pelicula();
        Matrix.nombre = "Matrix";
        Matrix.género = "Ciencia Ficción/Acción";
        Matrix.año = "1999";
        Matrix.director = "Lana y Lily Wachowski";
        Matrix.duración = "2h 16m";
        Matrix.MostrarInfo();
        
        Pelicula Infierno = new Pelicula();
        Infierno.nombre = "El Infierno";
        Infierno.género = "Comedia/Western";
        Infierno.año = "2010";
        Infierno.director = "Luis Estrada";
        Infierno.duración = "2h 26m";
        Infierno.MostrarInfo();
    }
    
}
