/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gabriel.proxyExemplo.service;

import com.gabriel.proxyExemplo.user.Cargo;
import com.gabriel.proxyExemplo.user.Usuario;

/**
 *
 * @author Gabriel Gomes
 */
public class ServicoProxy implements IServico{
    private IServico servicoReal;
    
    public ServicoProxy() {
        this.servicoReal = new ServicoReal();
    }
    
    @Override
    public void deletarCadastro(String id, Usuario usuario) {
        if(!usuario.getCargo().equals(Cargo.ADMIN)) {
            System.out.println("Acesso negado, apenas usuários com cargo ADMIN podem remover cadastros");
            return;
        }
        servicoReal.deletarCadastro(id, usuario);
    }
    
    @Override
    public void inserirCadastro(String id, String nome, int idade, String telefone, Usuario usuario) {
        servicoReal.inserirCadastro(id, nome, idade, telefone, usuario);
    }
}
