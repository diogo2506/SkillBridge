package br.com.fiap.resource;

import br.com.fiap.bo.UsuarioBO;
import br.com.fiap.to.UsuarioTO;
import jakarta.validation.Valid;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;

import java.util.ArrayList;

@Path("/usuario")
public class UsuarioResource {

    private UsuarioBO usuarioBO = new UsuarioBO();

    @POST
    @Consumes(MediaType.APPLICATION_JSON)
    public Response guardarLogin (@Valid UsuarioTO usuario){


        UsuarioTO resultado = usuarioBO.guardarLogin(usuario);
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
    @Produces(MediaType.APPLICATION_JSON)
    public Response verTodos(){
        ArrayList<UsuarioTO> resultado = usuarioBO.verTodos();
        Response.ResponseBuilder response = null;
        if(resultado != null){
            response = Response.ok();

        } else{
            response = Response.status(404);

        }
        response.entity(resultado);
        return response.build();

    }

    @GET
    @Path("/{id_usuario}")
    @Produces (MediaType.APPLICATION_JSON)
    public Response findById(@PathParam("id_usuario") int codigo){
        UsuarioTO resultado = usuarioBO.findById(codigo);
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
    @Path("/{id_usuario}")
    public Response deletarLogin(@PathParam("id_usuario") int codigo){
        Response.ResponseBuilder response = null;
        if(usuarioBO.deletarLogin(codigo)){
            response = Response.status(204);

        } else{
            response = Response.status(404);

        }
        return response.build();

    }

    @PUT
    @Path("/{id_usuario}")
    @Consumes (MediaType.APPLICATION_JSON)
    public Response atualizarLogin(@Valid UsuarioTO usuario, @PathParam("id_usuario") int codigo){
        usuario.setIdUsuario(codigo);
        UsuarioTO resultado = usuarioBO.atualizarLogin(usuario);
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
