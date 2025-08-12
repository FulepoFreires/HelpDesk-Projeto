package com.turmab.helpdesk.domain;

import javax.persistence.Entity;

import com.turmab.helpdesk.domain.enums.Perfil;

@Entity
public class Tecnico extends Pessoa {

    private static final long serialVersionUID = 1L;

    public Tecnico() {
        super(cpf, email, cpf, email, email);
        addPerfil(Perfil.TECNICO);
    }

    public Tecnico(Integer id, String nome, Integer cpf, String email, String senha) {
        super(id, nome, cpf, email, senha);
        addPerfil(Perfil.TECNICO);
    }
}