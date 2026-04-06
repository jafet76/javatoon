/**
 * LA CLASE HÍBRIDA 
 * Concepto POO MASIVO: ¡Superación de la Herencia Múltiple!
 * Es imposible hacer "extends Perro, Robot".
 * Pero SÍ es posible ser Personaje e Implementar todas las Interfaces 
 * que queramos, volviéndonos biológicamente ambas cosas.
 */
public class PerroRobot extends Personaje implements Canino, Robotico {

    public PerroRobot(String estiloVisual) {
        super(estiloVisual);
    }

    @Override
    public void correr() {
        System.out.println("El PerroRobot estilo " + estiloVisual + " corre a cuatro patas mecanizadas sacando chispas!");
    }

    @Override
    public void saltar() {
        System.out.println("El PerroRobot estilo " + estiloVisual + " usa cohetes en sus huellas para dar un super salto perruno.");
    }

    @Override
    public void bailar() {
        System.out.println("El PerroRobot estilo " + estiloVisual + " mueve su cola de metal mientras hace breakdance.");
    }

    @Override
    public String getTipo() {
        return "PerroRobot";
    }

    // ----------- CUMPLIMOS CON AMBOS CONTRATOS -----------

    @Override
    public void ladrar() {
        System.out.println("Bzz Bzz GUAU Bip! El PerroRobot estilo " + estiloVisual + " hace ladridos sintetizados.");
    }

    @Override
    public void dispararLaser() {
        System.out.println("Pew Pew Guau! El PerroRobot estilo " + estiloVisual + " dispara rayos normales por su hocico biónico!");
    }

    // --- SOBRECARGAS OBLIGADAS POR LAS NUEVAS ACTUALIZACIONES DE LAS INTERFACES ---
    @Override
    public void ladrar(int cuantasVeces) {
        System.out.println("El PerroRobot aulla cibernéticamente " + cuantasVeces + " veces!");
    }

    @Override
    public void dispararLaser(int nivelDePoder) {
        System.out.println("El PerroRobot escupe un rayo láser nivel " + nivelDePoder + " por su mandíbula biónica!");
    }
}
