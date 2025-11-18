package br.com.fiap.dao;

import br.com.fiap.to.UsuarioTO;

import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.ArrayList;

public class UsuarioDAO {

    public UsuarioTO guardarLogin(UsuarioTO usuario){

        String sql = "insert into t_skb_usuarios (nome, email, senha, idade) values (?,?,?,?)";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){

            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());
            ps.setInt(4, usuario.getIdade());




            if(ps.executeUpdate() > 0){
                return usuario;

            } else {
                return null;
            }
        } catch (SQLException e){
            System.out.println("[ERRO] de sql: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public UsuarioTO findById(int codigo){
        UsuarioTO usuario = new UsuarioTO();
        String sql = "select * from t_skb_usuarios where id_usuario =?";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ps.setInt(1, codigo);
            ResultSet rs = ps.executeQuery();
            if(rs.next()){
                usuario.setIdUsuario(rs.getInt("id_usuario"));
                usuario.setNome(rs.getString("nome"));
                usuario.setEmail(rs.getString("email"));
                usuario.setSenha(rs.getString("senha"));
                usuario.setIdade(rs.getInt("idade"));

            } else {
                return null;
            }
        } catch (SQLException e){
            System.out.println("[ERRO] ao achar id: " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return usuario;
    }

    public boolean deletarLogin(int codigo){
        String sql = "delete from t_skb_usuarios where id_usuario = ?";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ps.setInt(1, codigo);
            return ps.executeUpdate() > 0;

        }catch (SQLException e){
            System.out.println("[ERRO] ao deletar login " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public UsuarioTO atualizarLogin(UsuarioTO usuario){
        String sql = "update t_skb_usuarios set nome=?, email=?, senha=?, idade=? where id_usuario =?";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ps.setString(1, usuario.getNome());
            ps.setString(2, usuario.getEmail());
            ps.setString(3, usuario.getSenha());
            ps.setInt(4, usuario.getIdade());
            ps.setInt(5, usuario.getIdUsuario());

            if(ps.executeUpdate() > 0 ){
                return usuario;
            } else {
                return null;
            }

        }catch (SQLException e ){
            System.out.println("[ERRO] ao atualizar login " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return null;
    }

    public ArrayList<UsuarioTO> verTodos(){
        ArrayList<UsuarioTO> usuario = new ArrayList<UsuarioTO>();
        String sql = "select * from t_skb_usuarios order by id_usuario";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ResultSet rs = ps.executeQuery();
            if(rs != null){
                while(rs.next()){
                    UsuarioTO usuarios = new UsuarioTO();
                    usuarios.setIdUsuario(rs.getInt("id_usuario"));
                    usuarios.setNome(rs.getString("nome"));
                    usuarios.setEmail(rs.getString("email"));
                    usuarios.setSenha(rs.getString("senha"));
                    usuarios.setIdade(rs.getInt("idade"));
                    usuario.add(usuarios);

                }
            } else {
                return null;
            }
        } catch (SQLException e){
            System.out.println("[ERRO] " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return usuario;

    }








}
