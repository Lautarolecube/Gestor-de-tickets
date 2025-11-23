package com.mycompany.app;

public class TicketVip extends TicketBase implements IEstaPagado {

    public TicketVip(double precio, boolean estaPagado) {
        super(precio, estaPagado);
    }

    public boolean estaPagado() {
        return pagado;
    }
    
    public void tieneAccesoPreferencial(){
        
        estaPagado();
    }   


}
