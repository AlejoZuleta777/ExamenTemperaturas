public class Temperatura {
    String ciudad;
    String fecha;
    double valor;

    public Temperatura(String ciudad, String fecha, double valor) {
        this.ciudad = ciudad;
        this.fecha = fecha;
        this.valor = valor;
    }

    public String getCiudad() {
        return ciudad;
    }

    public String getFecha() {
        return fecha;
    }

    public double getValor() {
        return valor;
    }
}