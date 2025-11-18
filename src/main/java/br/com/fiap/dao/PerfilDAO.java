package br.com.fiap.dao;

import br.com.fiap.to.PerfilTO;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;

public class PerfilDAO {

    public PerfilTO guardarPerfil(PerfilTO perfil){

        String sql = "insert into t_skb_perfis (id_usuario, profissao_atual, anos_experiencia, nivel_educacao, skills, cidade ) values (?,?,?,?,?,?)";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){

            ps.setInt(1, perfil.getIdUsuario());
            ps.setString(2,perfil.getProfissaoAtual());
            ps.setInt(3, perfil.getAnosExperiencia());
            ps.setString(4, perfil.getNivelEducacao());
            ps.setString(5, perfil.getSkills());
            ps.setString(6, perfil.getCidade());




            if(ps.executeUpdate() > 0){
                return perfil;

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



    public boolean deletarPerfil(int idPerfil){
        String sql = "delete from t_skb_perfis where id_perfil = ?";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ps.setInt(1, idPerfil);
            return ps.executeUpdate() > 0;

        }catch (SQLException e){
            System.out.println("[ERRO] ao deletar login " + e.getMessage());
        }finally {
            ConnectionFactory.closeConnection();
        }
        return false;
    }

    public PerfilTO atualizarPerfil(PerfilTO perfil){
        String sql = "update t_skb_perfis set profissao_atual=?, anos_experiencia=?, nivel_educacao=?, skills=?, cidade=? where id_perfil =?";
        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ps.setString(1, perfil.getProfissaoAtual());
            ps.setInt(2, perfil.getAnosExperiencia());
            ps.setString(3, perfil.getNivelEducacao());
            ps.setString(4, perfil.getSkills());
            ps.setString(5, perfil.getCidade());
            ps.setInt(6, perfil.getIdPerfil());

            if(ps.executeUpdate() > 0 ){
                return perfil;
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

    public ArrayList<PerfilTO> verTodosPorPerfil(int idUsuario){
        ArrayList<PerfilTO> perfil = new ArrayList<>();
        String sql = "select * from t_skb_perfis where id_usuario = ?";

        try(PreparedStatement ps = ConnectionFactory.openConnection().prepareStatement(sql)){
            ps.setInt(1, idUsuario);
            ResultSet rs = ps.executeQuery();

            while(rs.next()){
                PerfilTO perfis = new PerfilTO();
                perfis.setIdPerfil(rs.getInt("id_perfil"));
                perfis.setIdUsuario(rs.getInt("id_usuario"));
                perfis.setProfissaoAtual(rs.getString("profissao_atual"));
                perfis.setAnosExperiencia(rs.getInt("anos_experiencia"));
                perfis.setNivelEducacao(rs.getString("nivel_educacao"));
                perfis.setSkills(rs.getString("skills"));
                perfis.setCidade(rs.getString("cidade"));

                perfil.add(perfis);
            }
        } catch (SQLException e){
            System.out.println("[ERRO] na consulta: " + e.getMessage());
        } finally {
            ConnectionFactory.closeConnection();
        }
        return perfil;
    }
}
