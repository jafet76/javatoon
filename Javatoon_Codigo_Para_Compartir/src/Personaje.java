/**
 * CLASE PERSONAJE (Ahora es una Clase Abstracta)
 * Concepto POO: Abstracción y Herencia base.
 * Esta clase ya no puede crear objetos reales (no haremos 'new Personaje'),
 * solo sirve como base o molde padrino para que Perros y Robots tengan
 * cosas en común sin tener que repetir código.
 */
public abstract class Personaje {

    // ATRIBUTOS
    // Concepto POO: 'protected' permite que solo las clases hijas directas
    // (Robot y Perro) tengan acceso directo a este atributo además del Get.
    protected String estiloVisual;

    // Concepto POO: 'static'. Una memoria global de la fábrica que todos comparten.
    public static int cantidadPersonajes = 0;

    // CONSTRUCTOR
    public Personaje(String estiloVisual) {
        this.estiloVisual = estiloVisual;
        cantidadPersonajes++; // Cada que se hornea un objeto, la fábrica sube el contador global.
    }

    /**
     * MÉTODOS ABSTRACTOS
     * Concepto POO: Métodos sin cuerpo. Obligamos a que cualquier hijo
     * que nazca de esta clase tenga que definir *CÓMO* correr, saltar y bailar.
     * Al hacer esto preparamos la magia del "Polimorfismo".
     */
    public abstract void correr();

    public abstract void saltar();

    public abstract void bailar();

    public abstract String getTipo();

    /**
     * MÉTODO COMÚN (Se hereda a todos los hijos tal cual)
     */
    public void interactuarCon(Personaje otroAmigo) {
        System.out.println("[INTERACCIÓN] El " + this.getTipo() + " (" + this.estiloVisual +
                ") comparte la escena con el " + otroAmigo.getTipo() + " (" + otroAmigo.getEstiloVisual() +
                ") y actúan juntos frente a la cámara!");
    }

    // GETTER COMÚN
    public String getEstiloVisual() {
        return estiloVisual;
    }

    // SETTER COMÚN
    // Concepto POO: Modifica de manera segura el atributo privado/protegido.
    public void setEstiloVisual(String nuevoEstilo) {
        this.estiloVisual = nuevoEstilo;
    }
}
