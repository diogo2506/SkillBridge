package br.com.fiap.resource;

import br.com.fiap.bo.PerfilBO;
import br.com.fiap.to.PerfilTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/perfil")
public class PerfilResource {


    private PerfilBO perfilBO = new PerfilBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response guardarPerfil (@Valid PerfilTO perfil){
        PerfilTO resultado = perfilBO.guardarPerfil(perfil);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.created(null);

        } else{
            response = Response.status(400);

        }
        response.entity(resultado);
        return response.build();
    }

    @GET
    @Path("/user/{id_usuario}")
    @Produces(MediaType.APPLICATION_JSON)
    public Response verTodosPorPerfil(@PathParam("id_usuario") int idUsuario){
        ArrayList<PerfilTO> resultado = perfilBO.verTodosPorPerfil(idUsuario);

        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.ok();

        } else{
            response = Response.status(404);

        }
        response.entity(resultado);
        return response.build();

    }

    @DELETE
    @Path("/user/{id_perfil}")
    public Response deletarPerfil(@PathParam("id_perfil") int idPerfil){
        Response.ResponseBuilder response = null;
        if(perfilBO.deletarPerfil(idPerfil)){
            response = Response.status(204);

        } else{
            response = Response.status(404);

        }
        return response.build();

    }

    @PUT
    @Path("/user/{id_perfil}")
    @Consumes (MediaType.APPLICATION_JSON)
    public Response atualizarPerfil(@Valid PerfilTO perfil, @PathParam("id_perfil") int idPerfil){
        perfil.setIdPerfil(idPerfil);
        PerfilTO resultado = perfilBO.atualizarPerfil(perfil);
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.created(null);

        } else{
            response = Response.status(400);

        }
        response.entity(resultado);
        return response.build();

    }


}
