package DB;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.Timestamp;

public class DBManager {
    private static final String URL = "jdbc:sqlite:test_results.db";

    public static void saveResult(String testName, String status) {

        String query = """
            INSERT INTO test_results (test_name, status, execution_time)
            VALUES (?, ?, ?)
            ON CONFLICT(test_name)
            DO UPDATE SET
            status = excluded.status,
            execution_time = excluded.execution_time
        """;

        try (Connection conn = DriverManager.getConnection(URL);
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setString(1, testName);
            ps.setString(2, status);
            ps.setTimestamp(3, new Timestamp(System.currentTimeMillis()));

            ps.executeUpdate();

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
