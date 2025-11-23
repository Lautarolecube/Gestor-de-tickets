package com.mycompany.app;

public class TicketPlateaBaja extends TicketGeneral implements IEstaPagado {

    public TicketPlateaBaja(double precio, boolean estaPagado) {
        super(precio, estaPagado);
    }
    
    public boolean estaPagado() {
        return this.pagado;
    }

}
