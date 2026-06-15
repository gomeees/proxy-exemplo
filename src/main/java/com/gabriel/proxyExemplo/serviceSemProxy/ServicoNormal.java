/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.gabriel.proxyExemplo.serviceSemProxy;

import com.gabriel.proxyExemplo.user.Cargo;
import com.gabriel.proxyExemplo.user.Usuario;

/**
 *
 * @author Gabriel Gomes
 */
public class ServicoNormal {
    public void inserirCadastro(String id, String nome, int idade, String telefone, Usuario usuario) {
        System.out.println("Cadastro inserido com sucesso");
    }
    
    public void deletarCadastro(String id, Usuario usuario) {
        if(!usuario.getCargo().equals(Cargo.ADMIN)) {
            System.out.println("Acesso negado, apenas usuários com cargo ADMIN podem remover cadastros");
            return;
        }
        System.out.println("Cadastro removido com sucesso");
    }
}
