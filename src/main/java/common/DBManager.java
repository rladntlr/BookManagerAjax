package common;

import javax.naming.Context;
import javax.naming.InitialContext;
import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBManager {
    public static Connection getConnection() {
        Connection con = null;
        try {
            Context context = new InitialContext();
            DataSource ds = (DataSource) context.lookup("java:comp/env/jdbc/madang"); // connection pool
            con = ds.getConnection();
        }catch(Exception e) {
            e.printStackTrace();
        }

        return con;
    }

    public static void releaseConnection(PreparedStatement pstmt, Connection con) {
        try {
            if( pstmt != null ) pstmt.close();
            if( con != null ) con.close(); // overriding 되어 있어서 객체를 종료하지 않고, 반납!
        }catch(Exception e) {
            e.printStackTrace();
        }
    }

    public static void releaseConnection(ResultSet rs, PreparedStatement pstmt, Connection con) {

        try {
            if(rs != null ) { rs.close(); }
            if(pstmt != null ) { pstmt.close(); }
            if(con != null ) { con.close(); }
        }catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void releaseConnection(AutoCloseable... closeables) {
        for (AutoCloseable c : closeables) {
            if (c != null) {
                try {
                    c.close();
                } catch (Exception e) {
                    e.printStackTrace();
                }
            }
        }
    }
}