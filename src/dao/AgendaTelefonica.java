package dao;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import conexao_db.Conexao;
import contato.Contato;

public class AgendaTelefonica {
	public void adicionarContato(Contato contato) {
		String sql = "INSERT INTO contatos (nome, telefone, email) VALUES (?, ?, ?)";
		
		try (Connection conn = Conexao.criarConexao();
			 PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1, contato.getNome());
			stmt.setString(2, contato.getTelefone());
			stmt.setString(3, contato.getEmail());
			stmt.executeUpdate();
			System.out.println("Contato adicionado.");
		}catch(SQLException e) {
			System.out.println("Não foi possível adicionar contato: " + e.getMessage());
		}
	}
	
	public List<Contato> listarContatos(){
		String sql = "SELECT * FROM contatos";
		List<Contato> contatos = new ArrayList<>();
		
		try (Connection conn = Conexao.criarConexao();
			 PreparedStatement stmt = conn.prepareStatement(sql);
			 ResultSet rs = stmt.executeQuery()) {
			while (rs.next()) {
				Contato contato = new Contato();
				contato.setNome(rs.getString("nome"));
				contato.setTelefone(rs.getString("telefone"));
				contato.setEmail(rs.getString("email"));
				contatos.add(contato);
			}
		}catch(SQLException e) {
			System.out.println("Erro ao listar contatos: " + e.getMessage());
		}
		return contatos;
	}
	
	public Contato buscarContato(String nome) {
		String sql = "SELECT * FROM contatos WHERE nome = ?";
		Contato contato = null;
		
		try(Connection conn = Conexao.criarConexao();
			PreparedStatement stmt = conn.prepareStatement(sql)) {
			stmt.setString(1, nome);
			
			try (ResultSet rs = stmt.executeQuery()){
				if (rs.next()) {
					contato = new Contato();
					contato.setNome(rs.getString("nome"));
					contato.setTelefone(rs.getString("telefone"));
					contato.setEmail(rs.getString("email"));
				}
			}
		}catch (SQLException e) {
			System.out.println("Não foi possível buscar contato: " + e.getMessage());
		}
		
		return contato;
	}
	
	public void removerContato(String nome) {
		String sql = "DELETE FROM contatos WHERE nome = ?";
		
		try (Connection conn = Conexao.criarConexao();
			 PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1, nome);
			int linhasDeletadas = stmt.executeUpdate();
			
			if(linhasDeletadas>0) {
				System.out.println("Contato removido.");
			}else {
				System.out.println("Nenhum contato encontrado.");
			}
		}catch(SQLException e) {
			System.out.println("Não foi possível remover contato: " + e.getMessage());
		}
	}
	
	public void editarContato(Contato contato, String nomeAntigo) {
		String sql = "UPDATE contatos SET nome = ?, telefone = ?, email = ? WHERE nome = ?";
		
		try (Connection conn = Conexao.criarConexao();
			 PreparedStatement stmt = conn.prepareStatement(sql)){
			stmt.setString(1, contato.getNome());
			stmt.setString(2, contato.getTelefone());
			stmt.setString(3, contato.getEmail());
			stmt.setString(4, nomeAntigo);
			int linhasEditadas = stmt.executeUpdate();
			if (linhasEditadas>0) {
				System.out.println("Contato editado.");
			}else {
				System.out.println("Não foi possível editar o contato.");
			}
		}catch (SQLException e) {
			System.out.println("Erro ao editar contato: " + e.getMessage());
		}
	}
}
