/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Controller;

import DAO.Exception_DAO;
import Model.Cliente;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;

/**
 *
 * @author p.monteiro
 */
public class Cliente_Controller {
    
    
     public boolean cadastrarCliente(String nome, String cpf, String email, String endereço, String dtNascimento) throws ParseException, Exception_DAO {
        if (nome != null && nome.length() > 0 && validarCPF(cpf) && email != null
                && email.length() > 0 && endereço != null && endereço.length() > 0 && validarData(dtNascimento)) {
            SimpleDateFormat formato = new SimpleDateFormat("dd/MM/yyyy");
            Date data = formato.parse(dtNascimento);
            Cliente cliente = new Cliente(nome, cpf, email, endereço, data);
            cliente.cadastrarCliente(cliente);
            return true;
        }
        return false;
    }
     
     public ArrayList<Cliente> listarClientes(String nome)throws Exception_DAO {
        return new Cliente().listarClientes(nome);
}
     
     
    private boolean validarCPF(String cpf) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    private boolean validarData(String dtNascimento) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

     
     
     
}
