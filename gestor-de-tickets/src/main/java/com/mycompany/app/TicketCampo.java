package com.mycompany.app;

public class TicketCampo extends TicketGeneral implements IEstaPagado {

    public TicketCampo(double precio, boolean pagado) {
        super(precio, pagado);
    }
    
    public void pagar(){
        pagado =true;
    }

    public boolean estaPagado() {
        return this.pagado;
    }

}
