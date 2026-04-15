package main.java.com.agencia;

import java.util.*;
import java.util.function.Function;

public class Main {
    public static void main(String[] args)
    {
        Stack<Espia> espias = new Stack<>();

        Espia e1 = new Espia("Espia1", Rango.AGENTE, Agencia.CIA);
        Espia e2 = new Espia("Espia2", Rango.AGENTE, Agencia.MI6);
        Espia e3 = new Espia("Espia3", Rango.AGENTE, Agencia.MOSSAD);
        Espia e4 = new Espia("Espia4", Rango.AGENTE, Agencia.KGB);
        Espia e5 = new Espia("Espia5", Rango.AGENTE, Agencia.INTERPOL);

        for (int j = 1; j <= 5; j++) {
            e1.agregarMisiones(j);
            e2.agregarMisiones(j + 1);
            e3.agregarMisiones(j + 2);
            e4.agregarMisiones(j + 3);
            e5.agregarMisiones(j + 4);
        }

        espias.push(e1);
        espias.push(e2);
        espias.push(e3);
        espias.push(e4);
        espias.push(e5);

        Jefe jefe = new Jefe("Director X", Rango.ELITE, Agencia.CIA);
        for (Espia e : espias)
        {
            jefe.agregarEspia(e);
        }

        System.out.println("\n--- Espías con ListIterator ---");
        ListIterator<Espia> listIterator = espias.listIterator();
        while (listIterator.hasNext())
        {
            Espia e = listIterator.next();
            System.out.println(e.getNombre() + " - " + e.getRango() + " - " + e.getAgencia());
        }

        System.out.println("\n--- Espías con Iterator ---");
        Iterator<Espia> iterator = jefe.getEspias().iterator();
        while (iterator.hasNext())
        {
            Espia e = iterator.next();
            System.out.println(e.getNombre() + " - " + e.getRango() + " - " + e.getAgencia());
        }

        System.out.println("\n--- Espías en MOSSAD ---");
        Deque<Espia> dequeEspias = new ArrayDeque<>(espias);
        dequeEspias.stream().filter(e -> e.getAgencia() == Agencia.MOSSAD).forEach(e -> System.out.println("Espía en MOSSAD: " + e.getNombre()));

        Function<Espia, Integer> totalMisiones = e -> e.getMisiones().stream().mapToInt(Integer::intValue).sum();

        System.out.println("\n--- Total de misiones ---");
        espias.get(0).verTotalMisiones(totalMisiones);
    }
}
