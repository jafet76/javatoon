/**
 * INTERFAZ ROBÓTICO
 * Concepto POO: Otro "contrato".
 * Si una clase implementa esta interfaz, está obligada por las leyes de Java
 * a tener el poder de dispararLaser.
 */
public interface Robotico {
    void dispararLaser();
    // Concepto POO: La interfaz ahora soporta y obliga la "Sobrecarga de Métodos".
    void dispararLaser(int nivelDePoder);
}
