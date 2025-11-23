package com.mycompany.app;

import org.junit.Test;

import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import java.util.List;


public class ExamenTest {


    public ExamenTest() {

    }

    @Test
    public void test1_clases_abstractas() {
        boolean ticketBase1 = java.lang.reflect.Modifier.isAbstract(TicketBase.class.getModifiers());
        boolean ticketGeneral1 = java.lang.reflect.Modifier.isAbstract(TicketGeneral.class.getModifiers());
        boolean ticketCampo1 = java.lang.reflect.Modifier.isAbstract(TicketCampo.class.getModifiers());
        boolean ticketPlateaBaja1 = java.lang.reflect.Modifier.isAbstract(TicketPlateaBaja.class.getModifiers());
        boolean ticketVip1 = java.lang.reflect.Modifier.isAbstract(TicketVip.class.getModifiers());
        boolean ticketFree1 = java.lang.reflect.Modifier.isAbstract(TicketFree.class.getModifiers());
        assertTrue(ticketBase1);
        assertTrue(ticketGeneral1);
        assertFalse(ticketCampo1);
        assertFalse(ticketPlateaBaja1);
        assertFalse(ticketVip1);
        assertFalse(ticketFree1);

        }


    @Test
    public void test2_interfaz() {
        boolean implementaInterfazEstaPagado = IEstaPagado.class.isAssignableFrom(TicketBase.class);
        assertTrue(implementaInterfazEstaPagado);
    }


    @Test
    public void test3_herencia() {

        boolean hereda1 = TicketGeneral.class.isAssignableFrom(TicketCampo.class);
        boolean hereda2 = TicketGeneral.class.isAssignableFrom(TicketPlateaBaja.class);
        assertTrue(hereda1);
        assertTrue(hereda2);

        boolean hereda3 = TicketBase.class.isAssignableFrom(TicketFree.class);
        boolean hereda4 = TicketBase.class.isAssignableFrom(TicketVip.class);
        assertTrue(hereda3);
        assertTrue(hereda4);

    }


    @Test
    public void test4_pagar() {
        TicketCampo ticketCampo = new TicketCampo(1500.0, false);
        ticketCampo.pagar();    
        assertTrue(ticketCampo.estaPagado());
    }


    @Test
    public void test5_constructores() {
       
        TicketCampo ticketCampo = new TicketCampo(1500.0, false);
        TicketPlateaBaja ticketPlateaBaja = new TicketPlateaBaja(2000.0, false);
        TicketVip ticketVip = new TicketVip(3000.0, false);
        TicketFree ticketFree = new TicketFree(0, true);
        
        assertTrue(ticketCampo != null);
        assertTrue(ticketPlateaBaja != null);
        assertTrue(ticketVip != null);  
        assertTrue(ticketFree != null);  
    }


    @Test
    public void test6_ticket_free() {
        TicketFree ticketFree = new TicketFree(0, true);
        assertTrue(ticketFree.estaPagado());
    }


    @Test
    public void test7_setPagado_inaccesible() {
        
        boolean esInaccesible = true;
        try {
            TicketBase.class.getMethod("setPagado", boolean.class);
            esInaccesible = false;
        } catch (NoSuchMethodException e) {
            esInaccesible = true;
        }
        assertTrue(esInaccesible);      
    }


    @Test
    public void test8_setPrecio_inaccesible() {
        
        boolean esInaccesible = true;
        try {
            TicketBase.class.getMethod("setPrecio", double.class);
            esInaccesible = false;
        } catch (NoSuchMethodException e) {
            esInaccesible = true;
        }
        assertTrue(esInaccesible);      
    } 


    @Test
    public void test9_filtros_tickets_paradigmasfuncional() {
                
        Evento evento = new Evento("Concierto Examen");

        TicketCampo ticket1 = new TicketCampo(1500.0, false);  
        TicketPlateaBaja ticket2 = new TicketPlateaBaja(2000.0, false);
        TicketVip ticket3 = new TicketVip(3000.0, false);
        TicketVip ticket4 = new TicketVip(3000.0, false);

        ticket2.pagar();
        ticket3.pagar();

        evento.agregar(ticket1);
        evento.agregar(ticket2);
        evento.agregar(ticket3);
        evento.agregar(ticket4);

        java.util.List<TicketBase> ticketsPagados = evento.obtenerTicketsPagados();
        assertTrue(ticketsPagados.size() == 2);
        assertTrue(ticketsPagados.contains(ticket2));
        assertTrue(ticketsPagados.contains(ticket3));

    }

    @Test
    public void test10_filtros_paradigmasfuncional() {
        EventoManager manager = new EventoManager(null);

        Evento evento1 = new Evento("Concierto 1");
        Evento evento2 = new Evento("Concierto Examen");
        Evento evento3 = new Evento("Concierto 2");
        Evento evento4 = new Evento("Concierto 3");

        manager.agregar(evento1);
        manager.agregar(evento2);
        manager.agregar(evento3);
        manager.agregar(evento4);
        
        List<Evento> eventosConExamen = manager.obtenerEventosConPalabra("Examen");
        assertTrue(eventosConExamen.size() == 1);
        assertTrue(eventosConExamen.contains(evento2)); 
    }  
}

