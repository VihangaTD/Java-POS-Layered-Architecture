/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pos.layered.dao;

import java.sql.SQLException;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Connection;
import pos.layered.db.DbConnection;

/**
 *
 * @author ASUS
 */
public class CrudUtil {
   
    private static PreparedStatement getPreparedStatement(String sql,Object... args) throws SQLException,ClassCastException {
        Connection connection = DbConnection.getInstance().getConnection();
        PreparedStatement preparedStatement = connection.prepareStatement(sql);
        if (args!=null) {
             for (int i = 0; i < args.length; i++) {
                preparedStatement.setObject(i+1, args[i]);                
            }
        }
        return preparedStatement;
    }
   
    public static boolean executeUpdate(String sql, Object... args) throws SQLException,ClassCastException{
        return getPreparedStatement(sql, args).executeUpdate()>0;
    }
    
    public static ResultSet executeQuery(String sql, Object... args) throws SQLException,ClassCastException{
        return getPreparedStatement(sql, args).executeQuery();
    }
} 
