package com.biblioteca.livros;

import java.sql.*;

public class DataBaseManager {
    private static final String URL = "jdbc:postgresql://localhost:5432/catalogo_livros";
    private static final String USER = "postgres";
    private static final String PASSWORD = "admin123"; // Troque pela senha do PostgreSQL

    // Método para inserir um livro no banco
    public static void inserirLivro(String titulo, String autor, String descricao) {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            String sql = "INSERT INTO livros (titulo, autor, descricao) VALUES (?, ?, ?)";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, titulo);
            stmt.setString(2, autor);
            stmt.setString(3, descricao);
            stmt.executeUpdate();
            System.out.println("Livro adicionado com sucesso!");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Método para listar todos os livros
    public static void listarLivros() {
        try (Connection conn = DriverManager.getConnection(URL, USER, PASSWORD)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT * FROM livros");

            System.out.println("\n--- LIVROS CADASTRADOS ---");
            while (rs.next()) {
                System.out.println("ID: " + rs.getInt("id"));
                System.out.println("Título: " + rs.getString("titulo"));
                System.out.println("Autor: " + rs.getString("autor"));
                System.out.println("------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
