/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package com.gabriel.proxyExemplo.service;

import com.gabriel.proxyExemplo.user.Usuario;

/**
 *
 * @author Gabriel Gomes
 */
public interface IServico {
    void inserirCadastro(String id, String nome, int idade, String telefone, Usuario usuario);
    void deletarCadastro(String id, Usuario usuario);
}
