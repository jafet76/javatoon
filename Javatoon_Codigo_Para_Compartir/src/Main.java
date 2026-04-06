/**
 * CLASE MAIN
 * Es el punto de inicio de cualquier aplicación en Java.
 * Sin el método estático 'main', el programa no puede ejecutarse.
 */
public class Main {
    public static void main(String[] args) {
        // Concepto POO: Instanciación del controlador del entorno de juego
        // Creamos un objeto de la clase MenuJuego para iniciar la interacción
        MenuJuego juego = new MenuJuego();

        // Concepto POO: Llamada de método
        // Le indicamos al objeto 'juego' que ejecute su acción principal
        juego.iniciarJuego();
    }
}
