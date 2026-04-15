package main.java.com.agencia;

import java.util.Stack;
import java.util.function.Function;

public class Espia
{
    private String nombre;
    private Rango rango;
    private Agencia agencia;
    private Stack<Integer> misiones;

    public Espia()
    {
        this.misiones = new Stack<>();
    }

    public Espia(String nombre, Rango rango, Agencia agencia)
    {
        this.nombre = nombre;
        this.rango = rango;
        this.agencia = agencia;
        this.misiones = new Stack<>();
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

    public String getNombre()
    {
        return nombre;
    }

    public Rango getRango()
    {
        return rango;
    }

    public Agencia getAgencia()
    {
        return agencia;
    }

    public Stack<Integer> getMisiones()
    {
        return misiones;
    }

    public void agregarMisiones(int mision)
    {
        misiones.push(mision);
    }

    public void verTotalMisiones(Function<Espia, Integer> funcion)
    {
        int total = funcion.apply(this);
        System.out.println("Total de misiones de " + nombre + ": " + total);
    }
}
