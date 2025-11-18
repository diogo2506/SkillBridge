package br.com.fiap.bo;

import br.com.fiap.dao.UsuarioDAO;
import br.com.fiap.to.UsuarioTO;

import java.util.ArrayList;

public class UsuarioBO {
    private UsuarioDAO usuarioDAO;

    public UsuarioTO guardarLogin(UsuarioTO usuario) {
        UsuarioDAO usuarioDAO = new UsuarioDAO();
        return usuarioDAO.guardarLogin(usuario);
    }

    public ArrayList<UsuarioTO> verTodos(){
        usuarioDAO = new UsuarioDAO();
        return usuarioDAO.verTodos();
    }

    public UsuarioTO findById(int codigo){
        usuarioDAO = new UsuarioDAO();
        return usuarioDAO.findById(codigo);

    }

    public boolean deletarLogin(int codigo){
        usuarioDAO = new UsuarioDAO();
        return usuarioDAO.deletarLogin(codigo);

    }

    public UsuarioTO atualizarLogin(UsuarioTO usuario){
        usuarioDAO = new UsuarioDAO();
        return usuarioDAO.atualizarLogin(usuario);

    }

}
