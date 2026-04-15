package main.java.com.agencia;

import java.util.ArrayDeque;
import java.util.Deque;

public class Jefe
{
    private String nombre;
    private Rango rango;
    private Agencia agencia;
    private Deque<Espia> espias;

    public Jefe()
    {
        this.espias = new ArrayDeque<>();
    }
    public Jefe(String nombre, Rango rango, Agencia agencia)
    {
        this.nombre = nombre;
        this.rango = rango;
        this.agencia = agencia;
        this.espias = new ArrayDeque<>();
    }

    public void setNombre(String nombre)
    {
        this.nombre = nombre;
    }

    public void setRango(Rango rango)
    {
        this.rango = rango;
    }

    public void setAgencia(Agencia agencia)
    {
        this.agencia = agencia;
    }

    public void agregarEspia(Espia e)
    {
        espias.add(e);
    }

    public Deque<Espia> getEspias()
    {
        return espias;
    }
}
