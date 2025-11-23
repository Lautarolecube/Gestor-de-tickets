package com.mycompany.app;
import java.util.ArrayList;
import java.util.List;



public class EventoManager {

    //Atributos
    public String titulo;
    private List<Evento> eventos = new ArrayList<>(); 

    //Constructor
    public EventoManager(String titulo) {
        this.titulo = titulo;
    }

    //Getters
    public String getTitulo() {
        return titulo;
    }

    //Metodos
    public void agregar(Evento evento) {
        eventos.add(evento);
    }


    public List<Evento> obtenerEventosConPalabra(String titulo) {

        List<Evento> eventosFiltrados = new ArrayList<>();

        for (Evento evento : eventos) {
            if (evento.getTitulo().contains(titulo)) {
                eventosFiltrados.add(evento);
            }
        }
        return eventosFiltrados;
    }

    

    public int obtenerEventosConPalabraTamaño(String titulo){
        return obtenerEventosConPalabra(titulo).size();
    }
}