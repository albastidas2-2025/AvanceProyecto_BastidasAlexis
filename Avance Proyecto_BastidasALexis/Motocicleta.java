/**
 * Motocicleta.java
 * Clase que representa una motocicleta y extiende Vehiculo.
 */

public class Motocicleta extends Vehiculo {
    private int cilindrada; // en cc

    /**
     * Constructor por defecto.
     */
    public Motocicleta() {
        super();
        this.cilindrada = 150;
    }

    /**
     * Constructor parametrizado.
     *
     * @param placa      placa de la moto
     * @param marca      marca
     * @param modelo     modelo
     * @param precioDia  precio por día
     * @param cilindrada cilindrada en cc (debe ser > 0)
     * @throws DatosInvalidosException si algún dato inicial es inválido
     */
    public Motocicleta(String placa, String marca, String modelo, double precioDia, int cilindrada) throws DatosInvalidosException {
        super(placa, marca, modelo, precioDia);
        if (cilindrada <= 0) {
            throw new DatosInvalidosException("La cilindrada debe ser mayor que 0.");
        }
        this.cilindrada = cilindrada;
    }

    /**
     * @return the cilindrada
     */
    public int getCilindrada() {
        return cilindrada;
    }

    /**
     * @param cilindrada the cilindrada to set (debe ser > 0)
     * @throws IllegalArgumentException si cilindrada <= 0
     */
    public void setCilindrada(int cilindrada) {
        if (cilindrada <= 0) {
            throw new IllegalArgumentException("La cilindrada debe ser mayor que 0.");
        }
        this.cilindrada = cilindrada;
    }

    @Override
    public String toString() {
        return String.format("Motocicleta: %s, cilindrada: %dcc", super.toString(), cilindrada);
    }
}