/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gabriel.proxyExemplo.service;

import com.gabriel.proxyExemplo.user.Usuario;

/**
 *
 * @author Gabriel Gomes
 */
public class ServicoReal implements IServico{
    @Override
    public void inserirCadastro(String id, String nome, int idade, String telefone, Usuario usuario) {
        System.out.println("Cadastro inserido com sucesso");
    }
    
    @Override
    public void deletarCadastro(String id, Usuario usuario) {
        System.out.println("Cadastro removido com sucesso");
    }
}
