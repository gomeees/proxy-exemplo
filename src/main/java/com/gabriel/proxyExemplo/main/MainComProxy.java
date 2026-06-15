/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.gabriel.proxyExemplo.main;

import com.gabriel.proxyExemplo.service.IServico;
import com.gabriel.proxyExemplo.service.ServicoProxy;
import com.gabriel.proxyExemplo.user.Cargo;
import com.gabriel.proxyExemplo.user.Usuario;

/**
 *
 * @author Gabriel Gomes
 */
public class MainComProxy {

    public static void main(String[] args) {
        Usuario usuarioComum = new Usuario("João", Cargo.USER);
        Usuario admin = new Usuario("Ana", Cargo.ADMIN);
        
        IServico servico = new ServicoProxy();
        
        servico.inserirCadastro("1", "Jonas", 30, "+55 (47) 91234-5678", usuarioComum);
        System.out.println("==========================================");
        servico.deletarCadastro("1", usuarioComum);
        System.out.println("==========================================");
        servico.deletarCadastro("1", admin);
    }
}
