package br.com.senac.dtos;

public class ParImparDtos {
    private double numero;
    private int resto;
    private String resultado;

    public ParImparDtos(int resto, String resultado) {
    }

    public double getNumero() {
        return numero;
    }

    public void setNumero(double numero) {
        this.numero = numero;
    }

    public int getResto() {
        return resto;
    }

    public void setResto(int resto) {
        this.resto = resto;
    }

    public String getResultado() {
        return resultado;
    }

    public void setResultado(String resultado) {
        this.resultado = resultado;
    }
}
