/**
 * Vehiculo.java
 * Clase base para representar un vehículo en el sistema de alquiler.
 * Contiene atributos comunes y lógica de validación básica.
 *
 * @author
 */
public class Vehiculo {
    private String placa;
    private String marca;
    private String modelo;
    private double precioDia;

    private static int contadorVehiculos = 0;

    /**
     * Constructor por defecto.
     * Inicializa campos con valores por defecto.
     */
    public Vehiculo() {
        this.placa = "";
        this.marca = "";
        this.modelo = "";
        this.precioDia = 1.0;
        contadorVehiculos++;
    }

    /**
     * Constructor parametrizado.
     * Valida parámetros y puede lanzar DatosInvalidosException.
     *
     * @param placa    placa del vehículo (no nula ni vacía)
     * @param marca    marca del vehículo
     * @param modelo   modelo del vehículo
     * @param precioDia precio por día (debe ser > 0)
     * @throws DatosInvalidosException si algún dato es inválido
     */
    public Vehiculo(String placa, String marca, String modelo, double precioDia) throws DatosInvalidosException {
        if (placa == null || placa.trim().isEmpty()) {
            throw new DatosInvalidosException("La placa no puede estar vacía.");
        }
        if (precioDia <= 0) {
            throw new DatosInvalidosException("El precio por día debe ser mayor que 0.");
        }
        this.placa = placa.trim();
        this.marca = marca == null ? "" : marca.trim();
        this.modelo = modelo == null ? "" : modelo.trim();
        this.precioDia = precioDia;
        contadorVehiculos++;
    }

    /**
     * @return the placa
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * @param placa the placa to set (no nula ni vacía)
     * @throws IllegalArgumentException si la placa es inválida
     */
    public void setPlaca(String placa) {
        if (placa == null || placa.trim().isEmpty()) {
            throw new IllegalArgumentException("La placa no puede ser nula o vacía.");
        }
        this.placa = placa.trim();
    }

    /**
     * @return the marca
     */
    public String getMarca() {
        return marca;
    }

    /**
     * @param marca the marca to set
     */
    public void setMarca(String marca) {
        this.marca = marca == null ? "" : marca.trim();
    }

    /**
     * @return the modelo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * @param modelo the modelo to set
     */
    public void setModelo(String modelo) {
        this.modelo = modelo == null ? "" : modelo.trim();
    }

    /**
     * @return the precioDia
     */
    public double getPrecioDia() {
        return precioDia;
    }

    /**
     * @param precioDia the precioDia to set (debe ser > 0)
     * @throws IllegalArgumentException si precioDia <= 0
     */
    public void setPrecioDia(double precioDia) {
        if (precioDia <= 0) {
            throw new IllegalArgumentException("El precio por día debe ser mayor que 0.");
        }
        this.precioDia = precioDia;
    }

    /**
     * @return contador de vehículos instanciados
     */
    public static int getContadorVehiculos() {
        return contadorVehiculos;
    }

    @Override
    public String toString() {
        return String.format("%s - %s %s (precio/día: %.2f)", placa, marca, modelo, precioDia);
    }
}
