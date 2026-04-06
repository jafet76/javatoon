/**
 * INTERFAZ CANINO
 * Concepto POO: Es un "contrato" de comportamiento.
 * Cualquier clase que firme este contrato (que diga "implements Canino")
 * jura solemne que tendrá código escrito para un método llamado ladrar().
 */
public interface Canino {
    void ladrar();
    // Concepto POO: La interfaz ahora soporta y obliga la "Sobrecarga de Métodos".
    void ladrar(int cuantasVeces);
}
