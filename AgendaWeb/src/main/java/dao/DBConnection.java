package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {

    private static Connection conn = null;

    public static Connection getConnection() throws SQLException {
        if (conn == null || conn.isClosed()) {
            try {
                // Carrega o driver SQLite
                Class.forName("org.sqlite.JDBC");

                // Caminho do banco relativo ao projeto web
                String dbPath = "C:/Users/davia/eclipse-workspace/AgendaWeb/src/main/webapp/WEB-INF/db/agenda.db";
                String url = "jdbc:sqlite:" + dbPath;

                conn = DriverManager.getConnection(url);
                System.out.println("Conexão com SQLite estabelecida com sucesso!");
            } catch (ClassNotFoundException e) {
                e.printStackTrace();
                throw new SQLException("Driver SQLite não encontrado!");
            }
        }
        return conn;
    }
}
