package org.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class AgendaServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    List<Map<String,Object>> ags = new ArrayList<>();
    try(Connection con = DBUtil.getConnection()){
      Statement st = con.createStatement();
      ResultSet rs = st.executeQuery("SELECT id,titulo,data_apresentacao,local FROM apresentacao ORDER BY data_apresentacao DESC");
      while(rs.next()){
        Map<String,Object> r = new HashMap<>();
        r.put("id", rs.getInt("id"));
        r.put("titulo", rs.getString("titulo"));
        r.put("data_apresentacao", rs.getDate("data_apresentacao"));
        r.put("local", rs.getString("local"));
        ags.add(r);
      }
    } catch(Exception e){ e.printStackTrace(); }
    req.setAttribute("apresentacoes", ags);
    req.getRequestDispatcher("/agenda.jsp").forward(req, resp);
  }

  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String action = req.getParameter("action");
    if("create".equals(action)){
      String titulo = req.getParameter("titulo");
      String data = req.getParameter("data_apresentacao");
      String local = req.getParameter("local");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("INSERT INTO apresentacao(titulo,data_apresentacao,local) VALUES(?,?,?)");
        ps.setString(1,titulo); ps.setDate(2, Date.valueOf(data)); ps.setString(3,local);
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    } else if("delete".equals(action)){
      String id = req.getParameter("id");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("DELETE FROM apresentacao WHERE id=?");
        ps.setInt(1, Integer.parseInt(id));
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    }
    resp.sendRedirect("agenda");
  }
}
