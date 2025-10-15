package org.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class MusicoServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    List<Map<String,Object>> musicos = new ArrayList<>();
    try(Connection con = DBUtil.getConnection()){
      Statement st = con.createStatement();
      ResultSet rs = st.executeQuery("SELECT id,nome,instrumento,contato FROM musico ORDER BY id DESC");
      while(rs.next()){
        Map<String,Object> r = new HashMap<>();
        r.put("id", rs.getInt("id"));
        r.put("nome", rs.getString("nome"));
        r.put("instrumento", rs.getString("instrumento"));
        r.put("contato", rs.getString("contato"));
        musicos.add(r);
      }
    } catch(Exception e){ e.printStackTrace(); }
    req.setAttribute("musicos", musicos);
    req.getRequestDispatcher("/musicos.jsp").forward(req, resp);
  }

  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String action = req.getParameter("action");
    if("create".equals(action)){
      String nome = req.getParameter("nome");
      String instr = req.getParameter("instrumento");
      String cont = req.getParameter("contato");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("INSERT INTO musico(nome,instrumento,contato) VALUES(?,?,?)");
        ps.setString(1,nome); ps.setString(2,instr); ps.setString(3,cont);
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    } else if("delete".equals(action)){
      String id = req.getParameter("id");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("DELETE FROM musico WHERE id=?");
        ps.setInt(1, Integer.parseInt(id));
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    }
    resp.sendRedirect("musicos");
  }
}
