/**
 * CLASE PERRO
 * Concepto POO: Implementación de Interfaces.
 * Firma el contrato "Canino", que lo obliga a tener el método ladrar().
 */
public class Perro extends Personaje implements Canino {

    public Perro(String estiloVisual) {
        super(estiloVisual);
    }

    @Override
    public void correr() {
        System.out.println("El Perro estilo " + estiloVisual + " corre a cuatro patas moviendo la colita");
    }

    @Override
    public void saltar() {
        System.out.println("El Perro estilo " + estiloVisual + " brinca queriendo alcanzar una pelota!");
    }

    @Override
    public void bailar() {
        System.out.println("El Perro estilo " + estiloVisual + " da vueltas muy rápido persiguiendo su propia cola!");
    }

    @Override
    public String getTipo() {
        return "Perro";
    }

    // Cumplimiento del contrato Interfaz Canina
    @Override
    public void ladrar() {
        System.out.println("Guau guau guau! El Perro estilo " + estiloVisual + " ladra y aulla (auuuuuu).");
    }

    // SOBRECARGA DE MÉTODOS (OVERLOADING)
    // Concepto POO: Mismo nombre de método, distintos parámetros.
    public void ladrar(int cuantasVeces) {
        System.out.println("El perro aulla " + cuantasVeces + " veces muy rápido por la luna.");
    }
}
