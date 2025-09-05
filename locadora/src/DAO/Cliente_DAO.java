/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package DAO;

import Model.Cliente;
import com.sun.jdi.connect.spi.Connection;
import java.util.ArrayList;

/**
 *
 * @author p.monteiro
 */
public class Cliente_DAO {

    public void cadastrarCliente(Cliente cliente) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
// MEXER
    public ArrayList<Cliente> listarClientes(String nome) throws Exception_DAO{
        String sql = "select * from cliente where nome like '%" + nome +"%' order by nome";
         
       Connection Connection= null;
       //PreparedStatement pStatement= null;
       ArrayList<Cliente> cliente= null;
       
    try {
      Connection= (Connection) new Connection_MVC().getConnection();
     // pStatement= Connection.prepareStatement(sql);
     // ResultSet rs= pStatement.executeQuery(sql);
      
      if(rs!=null){
        cliente= new ArrayList<>();
        while(rs.next()){
            Cliente cliente= new Cliente();
            cliente.setcodcliente(rs.getInt("codcliente"));
            cliente.setnome(rs.getString("nome"));
            cliente.setcpf(rs.getString("cpf"));
            cliente.setemail(rs.getString("email"));
            cliente.setendereço(rs.getString("endereço"));
            cliente.setdtNascimento(rs.getDate("DataNascimento"));
            cliente.add(cliente);
        }
      }
      
    }
    
    }
    
    
//NÃO MEXER
    public void alterarCliente(Cliente cliente) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

    public void apagarCliente(Cliente cliente) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
    
}
