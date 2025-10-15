package org.example;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.InputStream;

public class DBUtil {
  private static String url;
  private static String user;
  private static String pass;

  static {
    try {
      InputStream in = DBUtil.class.getResourceAsStream("/db.properties");
      Properties p = new Properties();
      p.load(in);
      url = p.getProperty("db.url");
      user = p.getProperty("db.user");
      pass = p.getProperty("db.pass");
      Class.forName("com.mysql.cj.jdbc.Driver");
    } catch(Exception e){
      e.printStackTrace();
    }
  }

  public static Connection getConnection() throws SQLException {
    return DriverManager.getConnection(url, user, pass);
  }
}
