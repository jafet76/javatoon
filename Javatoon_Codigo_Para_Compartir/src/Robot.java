/**
 * CLASE ROBOT
 * Concepto POO: Implementación de Interfaces.
 * Ahora Robot formalmente dice a toda la máquina Java que cuenta con la
 * habilidad
 * certificada de ser "Robotico", por lo cual está OBLIGADO a tener
 * dispararLaser().
 */
public class Robot extends Personaje implements Robotico {

    public Robot(String estiloVisual) {
        super(estiloVisual);
    }

    @Override
    public void correr() {
        System.out.println("El Robot estilo " + estiloVisual + " va a toda velocidad utilizando unos propulsores en sus pies!");
    }

    @Override
    public void saltar() {
        System.out.println("El Robot estilo " + estiloVisual + " activa sus propulsores e impulsa un salto de 5 metros!");
    }

    @Override
    public void bailar() {
        System.out.println(
                "El Robot estilo " + estiloVisual + " hace el clásico moonwalk de MJ ('Baby love never feel so good,uhh. ').");
    }

    @Override
    public String getTipo() {
        return "Robot";
    }

    // Al haber dicho 'implements Robotico', este método ya no es solo
    // inventado aquí, es el sagrado cumplimiento de su contrato.
    @Override
    public void dispararLaser() {
        System.out.println("Pew Pew Pew! El Robot estilo " + estiloVisual + " dispara desde sus ojos con un rashoo laseeeeer.");
    }

    // SOBRECARGA DE MÉTODOS (OVERLOADING)
    // Concepto POO: Mismo nombre de método, distintos parámetros.
    public void dispararLaser(int nivelDePoder) {
        System.out.println("Pew Pew! El Robot dispara un láser masivo nivel " + nivelDePoder + "!");
    }
}
