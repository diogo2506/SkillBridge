package br.com.fiap.bo;

import br.com.fiap.dao.PerfilDAO;
import br.com.fiap.dao.UsuarioDAO;
import br.com.fiap.to.PerfilTO;
import br.com.fiap.to.UsuarioTO;

import java.util.ArrayList;

public class PerfilBO {
    private PerfilDAO perfilDAO = new PerfilDAO();

    public PerfilTO guardarPerfil(PerfilTO perfil) {
        return perfilDAO.guardarPerfil(perfil);
    }

    public ArrayList<PerfilTO> verTodosPorPerfil(int idUsuario){
        return perfilDAO.verTodosPorPerfil(idUsuario);
    }


    public boolean deletarPerfil(int idPerfil){
        perfilDAO = new PerfilDAO();
        return perfilDAO.deletarPerfil(idPerfil);

    }

    public PerfilTO atualizarPerfil(PerfilTO idPerfil){
        perfilDAO = new PerfilDAO();
        return perfilDAO.atualizarPerfil(idPerfil);

    }
}
