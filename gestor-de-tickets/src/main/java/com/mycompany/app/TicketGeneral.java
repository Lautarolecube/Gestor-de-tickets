
package com.mycompany.app;

public abstract class TicketGeneral extends TicketBase implements IEstaPagado {

    public TicketGeneral(double precio, boolean pagado) {
        super(precio, pagado);
    }

    public void pagar(){
        pagado =true;
    }

    public boolean estaPagado() {
        return this.pagado;
    }

}
