package org.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class CoristaServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    List<Map<String,Object>> coristas = new ArrayList<>();
    try(Connection con = DBUtil.getConnection()){
      Statement st = con.createStatement();
      ResultSet rs = st.executeQuery("SELECT id,nome,email,telefone,instrumento FROM corista ORDER BY id DESC");
      while(rs.next()){
        Map<String,Object> r = new HashMap<>();
        r.put("id", rs.getInt("id"));
        r.put("nome", rs.getString("nome"));
        r.put("email", rs.getString("email"));
        r.put("telefone", rs.getString("telefone"));
        r.put("instrumento", rs.getString("instrumento"));
        coristas.add(r);
      }
    } catch(Exception e){ e.printStackTrace(); }
    req.setAttribute("coristas", coristas);
    req.getRequestDispatcher("/coristas.jsp").forward(req, resp);
  }

  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String action = req.getParameter("action");
    if("create".equals(action)){
      String nome = req.getParameter("nome");
      String email = req.getParameter("email");
      String tel = req.getParameter("telefone");
      String instr = req.getParameter("instrumento");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("INSERT INTO corista(nome,email,telefone,instrumento) VALUES(?,?,?,?)");
        ps.setString(1,nome); ps.setString(2,email); ps.setString(3,tel); ps.setString(4,instr);
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    } else if("delete".equals(action)){
      String id = req.getParameter("id");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("DELETE FROM corista WHERE id=?");
        ps.setInt(1, Integer.parseInt(id));
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    }
    resp.sendRedirect("coristas");
  }
}
