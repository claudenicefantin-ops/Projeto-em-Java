/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.Date;

/**
 *
 * @author p.monteiro
 */
public class Item {
    // cod item, data locação, data entrega, valor, tipo

private Integer codItem;
private Date DataLocacao;
private Date DataEntrega;
private double valor ;
private String tipo;

private Cliente cliente;

    public Item(Integer codItem, Date DataLocacao, Date DataEntrega, double valor, String tipo, Cliente cliente) {
        this.codItem = codItem;
        this.DataLocacao = DataLocacao;
        this.DataEntrega = DataEntrega;
        this.valor = valor;
        this.tipo = tipo;
        this.cliente = cliente;
    }










    public Integer getCodItem() {
        return codItem;
    }

    public void setCodItem(Integer codItem) {
        this.codItem = codItem;
    }

    public Date getDataLocacao() {
        return DataLocacao;
    }

    public void setDataLocacao(Date DataLocacao) {
        this.DataLocacao = DataLocacao;
    }

    public Date getDataEntrega() {
        return DataEntrega;
    }

    public void setDataEntrega(Date DataEntrega) {
        this.DataEntrega = DataEntrega;
    }

    public double getValor() {
        return valor;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }
    





}
