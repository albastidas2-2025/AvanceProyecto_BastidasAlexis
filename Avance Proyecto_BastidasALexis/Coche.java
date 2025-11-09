/**
 * Coche.java
 * Clase que representa un coche y extiende Vehiculo.
 */

public class Coche extends Vehiculo {
    private int numPuertas;

    /**
     * Constructor por defecto.
     */
    public Coche() {
        super();
        this.numPuertas = 4;
    }

    /**
     * Constructor parametrizado.
     *
     * @param placa      placa del coche
     * @param marca      marca
     * @param modelo     modelo
     * @param precioDia  precio por día
     * @param numPuertas número de puertas (debe ser > 0)
     * @throws DatosInvalidosException si algún dato inicial es inválido
     */
    public Coche(String placa, String marca, String modelo, double precioDia, int numPuertas) throws DatosInvalidosException {
        super(placa, marca, modelo, precioDia);
        if (numPuertas <= 0) {
            throw new DatosInvalidosException("El número de puertas debe ser mayor que 0.");
        }
        this.numPuertas = numPuertas;
    }

    /**
     * @return the numPuertas
     */
    public int getNumPuertas() {
        return numPuertas;
    }

    /**
     * @param numPuertas the numPuertas to set (debe ser > 0)
     * @throws IllegalArgumentException si numPuertas <= 0
     */
    public void setNumPuertas(int numPuertas) {
        if (numPuertas <= 0) {
            throw new IllegalArgumentException("El número de puertas debe ser mayor que 0.");
        }
        this.numPuertas = numPuertas;
    }

    @Override
    public String toString() {
        return String.format("Coche: %s, puertas: %d", super.toString(), numPuertas);
    }
}