package com.autobots.automanager.modelos;

import java.util.List;

import org.springframework.hateoas.Link;
import org.springframework.hateoas.server.mvc.WebMvcLinkBuilder;
import org.springframework.stereotype.Component;

import com.autobots.automanager.controles.ClienteControle;
import com.autobots.automanager.entidades.Cliente;

@Component
public class AdicionadorLinkCliente implements AdicionadorLink<Cliente> {

@Override
public void adicionarLink(List<Cliente> lista) {
    for (Cliente cliente : lista) {
        adicionarLink(cliente);
    }
}

@Override
public void adicionarLink(Cliente objeto) {

    long id = objeto.getId();

    Link self = WebMvcLinkBuilder
            .linkTo(WebMvcLinkBuilder
                    .methodOn(ClienteControle.class)
                    .obterCliente(id))
            .withSelfRel();

    Link lista = WebMvcLinkBuilder
            .linkTo(WebMvcLinkBuilder
                    .methodOn(ClienteControle.class)
                    .obterClientes())
            .withRel("todos-clientes");

    Link deletar = WebMvcLinkBuilder
            .linkTo(WebMvcLinkBuilder
                    .methodOn(ClienteControle.class)
                    .excluirCliente(objeto))
            .withRel("deletar");

    Link atualizar = WebMvcLinkBuilder
            .linkTo(WebMvcLinkBuilder
                    .methodOn(ClienteControle.class)
                    .atualizarCliente(objeto))
            .withRel("atualizar");

    objeto.add(self);
    objeto.add(lista);
    objeto.add(deletar);
    objeto.add(atualizar);
	}
}