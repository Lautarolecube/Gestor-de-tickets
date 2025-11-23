package com.mycompany.app;

public class TicketFree extends TicketGeneral {

    public TicketFree(double precio, boolean pagado) {
        super(precio, pagado);
    }

    public boolean estaPagado() {
        return this.pagado;
    }
}
