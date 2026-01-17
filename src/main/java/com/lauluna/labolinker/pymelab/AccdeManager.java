package com.lauluna.labolinker.pymelab;


import javax.xml.transform.Result;
import java.io.File;
import java.sql.*;
import java.util.*;

public class AccdeManager {
    private Connection connection;

    public AccdeManager(String filePath) {
        // Verificar que el archivo existe
        File file = new File(filePath);
        if (!file.exists()) {
            throw new RuntimeException("❌ Archivo no encontrado: " + filePath);
        }

        String url = "jdbc:ucanaccess://" + filePath;

        Properties props = new Properties();
        props.put("user", "");
        props.put("password", "");
        props.put("charSet", "UTF-8");


        // Deshabilitar logging detallado
        java.util.logging.Logger.getLogger("ucanaccess")
                .setLevel(java.util.logging.Level.SEVERE);

        Connection conn = null;

        try {
            Class.forName("net.ucanaccess.jdbc.UcanaccessDriver");

            conn = DriverManager.getConnection(url, props);
            this.connection = conn;

            System.out.println("🔓 Conexión establecida en modo ESCRITURA");
        } catch (SQLException e) {
            this.connection = null;
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> getTablas() throws SQLException {
        List<String> tablas = new ArrayList<>();
        DatabaseMetaData meta = connection.getMetaData();
        ResultSet rs = meta.getTables(null, null, "%", new String[]{"TABLE"});

        while (rs.next()) {
            tablas.add(rs.getString("TABLE_NAME"));
        }

        return tablas;
    }

    public int insertInforme(String paciente) {
        try {
            Statement st = connection.createStatement();

            int newId = lastInsertedInfome() + 1;

            String sql =
                    "INSERT INTO INFORME (INFORMENUMERO, PACIENTE) VALUES (" +
                            newId + ", " +
                            "'" + paciente.replace("'", "''") + "'" +
                            ")";

            System.out.println(sql);

            int rows = st.executeUpdate(sql);

            return rows;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }

    }

    public int lastInsertedInfome() {
        Map<String, Object> rs = topInforme(1).getFirst();

        try {
            return Integer.parseInt((String) rs.get("INFORMENUMERO"));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public List<String> topStringInforme(int limit) {
        String sql = "SELECT TOP " + limit + " INFORMENUMERO, FECHAINFORME, PACIENTE FROM INFORME ORDER BY INFORMENUMERO DESC";
        List<String> informes = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                String informe = String.format(
                        "Número: %s, Fecha: %s, Paciente: %s",
                        rs.getString("INFORMENUMERO"),
                        rs.getDate("FECHAINFORME"),
                        rs.getString("PACIENTE")
                );
                informes.add(informe);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }

        return informes;
    }

    public List<Map<String, Object>> topInforme(int limit) {
        String sql = "SELECT TOP " + limit + " INFORMENUMERO, FECHAINFORME, PACIENTE FROM INFORME ORDER BY INFORMENUMERO DESC";
        List<Map<String, Object>> informes = new ArrayList<>();

        try (PreparedStatement pstmt = connection.prepareStatement(sql);
             ResultSet rs = pstmt.executeQuery()) {
            while (rs.next()) {
                Map<String, Object> fila = new HashMap<>();
                fila.put("INFORMENUMERO", rs.getString("INFORMENUMERO"));
                fila.put("FECHAINFORME", rs.getDate("FECHAINFORME"));
                fila.put("PACIENTE", rs.getString("PACIENTE"));

                informes.add(fila);
            }

        } catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }

        return informes;
    }


    public void close() {
        if (connection != null) {
            try {
                connection.close();
                System.out.println("🔒 Conexión cerrada");
            } catch (SQLException e) {
                System.err.println("Error al cerrar conexión: " + e.getMessage());
            }
        }
    }




    public static void main(String[] args) {
        String path = "/home/lau/Documents/pymelab/aver.accde";

        try {
            AccdeManager db = new AccdeManager(path);

            System.out.println("\n📊 TABLAS DISPONIBLES:");
            for (String tabla : db.getTablas()) {
                System.out.println("  • " + tabla);
            }

            System.out.println("Ultimo ID: " + db.lastInsertedInfome());

            db.insertInforme("Lautaro Luna");

            System.out.println("\n📊 ULTIMOS 5 INFORMES:");
            for (String informe : db.topStringInforme(5)) {
                System.out.println(informe);
            }

            db.close();
        }  catch (SQLException e) {
            throw new RuntimeException(e.getMessage());
        }


    }
}
