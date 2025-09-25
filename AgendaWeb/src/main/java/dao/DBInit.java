package dao;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.Statement;

public class DBInit {
    public static void main(String[] args) {
        try {
            // Caminho da pasta db
            String dbFolderPath = System.getProperty("user.dir") + "/src/main/webapp/WEB-INF/db";
            File dbFolder = new File(dbFolderPath);
            if (!dbFolder.exists()) {
                dbFolder.mkdirs(); // cria a pasta se não existir
                System.out.println("Pasta db criada em: " + dbFolder.getAbsolutePath());
            }

            // Caminho completo do banco
            String dbPath = dbFolderPath + "/agenda.db";
            String url = "jdbc:sqlite:" + dbPath;

            // Conexão e criação das tabelas
            try (Connection conn = DriverManager.getConnection(url);
                 Statement stmt = conn.createStatement()) {

                String sqlUsuarios = "CREATE TABLE IF NOT EXISTS usuarios ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "nome TEXT NOT NULL,"
                        + "email TEXT NOT NULL UNIQUE,"
                        + "senha TEXT NOT NULL"
                        + ");";
                stmt.execute(sqlUsuarios);

                String sqlContatos = "CREATE TABLE IF NOT EXISTS contatos ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "usuario_id INTEGER NOT NULL,"
                        + "nome TEXT NOT NULL,"
                        + "sobrenome TEXT NOT NULL,"
                        + "data_nascimento TEXT NOT NULL,"
                        + "parentesco TEXT,"
                        + "FOREIGN KEY(usuario_id) REFERENCES usuarios(id)"
                        + ");";
                stmt.execute(sqlContatos);

                String sqlTelefones = "CREATE TABLE IF NOT EXISTS telefones ("
                        + "id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "contato_id INTEGER NOT NULL,"
                        + "numero TEXT NOT NULL,"
                        + "FOREIGN KEY(contato_id) REFERENCES contatos(id)"
                        + ");";
                stmt.execute(sqlTelefones);

                System.out.println("Banco agenda.db criado com sucesso em: " + dbPath);

            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
