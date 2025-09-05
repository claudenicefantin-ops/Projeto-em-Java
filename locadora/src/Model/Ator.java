/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.ArrayList;



/**
 *
 * @author p.monteiro
 */
public class Ator {
// cod ator, nome e nacionalidade 
    
private Integer CodAtor;
private String nome;
private String nacionalidade ;

private ArrayList<Filme> filmes=new ArrayList<Filme>();

    public Ator(Integer CodAtor, String nome, String nacionalidade) {
        this.CodAtor = CodAtor;
        this.nome = nome;
        this.nacionalidade = nacionalidade;
    }


    
    
  

    public Integer getCodAtor() {
        return CodAtor;
    }

    public void setCodAtor(Integer CodAtor) {
        this.CodAtor = CodAtor;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public ArrayList<Filme> getFilmes() {
        return filmes;
    }

    public void setFilmes(ArrayList<Filme> filmes) {
        this.filmes = filmes;
    }




}
