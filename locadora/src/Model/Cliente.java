/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import DAO.Cliente_DAO;
import DAO.Exception_DAO;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author p.monteiro
 */
public class Cliente {
 // cod cliente,nome, endereço, cpf, data de nascimento
 // email
    
private Integer codcliente;
private String nome;
private String endereco;
private String cpf;
private Date DataNascimento;
private String email;    

private ArrayList<Item> itens=new ArrayList<Item>();

// construtor
    public Cliente(String nome, String endereco, String email, String cpf, Date DataNascimento) {
        this.codcliente = codcliente;
        this.nome = nome;
        this.endereco = endereco;
        this.cpf = cpf;
        this.DataNascimento = DataNascimento;
        this.email = email;
    }






// getter e setter
    public Integer getCodcliente() {
        return codcliente;
    }

    public void setCodcliente(Integer codcliente) {
        this.codcliente = codcliente;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEndereco() {
        return endereco;
    }

    public void setEndereco(String endereco) {
        this.endereco = endereco;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public Date getDataNascimento() {
        return DataNascimento;
    }

    public void setDataNascimento(Date DataNascimento) {
        this.DataNascimento = DataNascimento;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public ArrayList<Item> getItens() {
        return itens;
    }

    public void setItens(ArrayList<Item> itens) {
        this.itens = itens;
    }

// crud
public void cadastrarCliente(Cliente cliente) throws Exception_DAO {      
        new Cliente_DAO().cadastrarCliente(cliente);
    }

    public ArrayList<Cliente> listarClientes(String nome) throws Exception_DAO {
        return new Cliente_DAO().listarClientes(nome);
    }

    public void alterarCliente(Cliente cliente) throws Exception_DAO {      
        new Cliente_DAO().alterarCliente(cliente);
    }
   
    public void apagarCliente(Cliente cliente) throws Exception_DAO {      
        new Cliente_DAO().apagarCliente(cliente);
    }


}
