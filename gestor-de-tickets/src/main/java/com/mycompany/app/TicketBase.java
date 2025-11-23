package com.mycompany.app;


public abstract class TicketBase implements IEstaPagado {
    public double precio;
    public boolean pagado;


    //Constructor 
    public TicketBase(double precio, boolean pagado){
        this.precio = precio;
        this.pagado = pagado;
    }

    //Getters
    public double getPrecio() {
        return precio;
    }

    public boolean getPagado(){
        return pagado;
    }

    //Metodos
    public boolean estaPagado(){
        return this.pagado;
    }

    public void pagar(){
        this.pagado = true;
    }

}