package com.andreslagos.teatromoro;

public class Asiento{
    private final int numero;
    private String estado;
    
    public Asiento(int numero){
        this.numero = numero;
        this.estado = "Disponible";
    }
    public int getNumero() {
        return numero;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
}
