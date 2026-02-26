package sistema;

public class Cajero {

    private int[] denominaciones = {20000, 10000, 2000, 1000, 500, 200, 50};
    private String[] tipo = {"Billete", "Billete", "Billete", "Billete",
                             "Moneda", "Moneda", "Moneda"};

    private int[] existencias = new int[7];

    public void setExistencias(int[] existencias) {
        this.existencias = existencias;
    }

    public int[] calcularDevuelta(int valor) {

        int[] resultado = new int[7];
        int restante = valor;

        for (int i = 0; i < denominaciones.length; i++) {

            int cantidadNecesaria = restante / denominaciones[i];

            if (cantidadNecesaria > existencias[i]) {
                cantidadNecesaria = existencias[i];
            }

            resultado[i] = cantidadNecesaria;
            restante -= cantidadNecesaria * denominaciones[i];
        }

        return resultado;
    }

    public int[] getDenominaciones() {
        return denominaciones;
    }

    public String[] getTipo() {
        return tipo;
    }
}
