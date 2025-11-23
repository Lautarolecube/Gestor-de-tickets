package com.mycompany.app;
import java.util.ArrayList;
import java.util.List;

public class Evento extends EventoManager {

    private List<TicketBase> tickets = new ArrayList<>();

    public Evento(String titulo) {
       super(titulo);
    }

    //Metodos 
    public void agregar(TicketBase ticket) {
        this.tickets.add(ticket);
    }

    public List<TicketBase> obtenerTicketsPagados() {
        List<TicketBase> pagados = new ArrayList<>();
        for (TicketBase ticket : this.tickets) {
            if (ticket.estaPagado()) {
                pagados.add(ticket);
            }
        }
        return pagados;
    }


    public int tamañoListaTicketsPagados() {

        List<TicketBase> ticketsPagados = new ArrayList<>();
        for (TicketBase ticket : this.tickets) {
            if (ticket.estaPagado()) {
                ticketsPagados.add(ticket);
            }
        }
        return ticketsPagados.size();
    }

}
