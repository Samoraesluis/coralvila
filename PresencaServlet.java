package org.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class PresencaServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    List<Map<String,Object>> coristas = new ArrayList<>();
    List<Map<String,Object>> apresentacoes = new ArrayList<>();
    try(Connection con = DBUtil.getConnection()){
      Statement st = con.createStatement();
      ResultSet rs = st.executeQuery("SELECT id,nome FROM corista ORDER BY nome");
      while(rs.next()){
        Map<String,Object> r = new HashMap<>();
        r.put("id", rs.getInt("id"));
        r.put("nome", rs.getString("nome"));
        coristas.add(r);
      }
      rs = st.executeQuery("SELECT id,titulo,data_apresentacao FROM apresentacao ORDER BY data_apresentacao DESC");
      while(rs.next()){
        Map<String,Object> r = new HashMap<>();
        r.put("id", rs.getInt("id"));
        r.put("titulo", rs.getString("titulo"));
        r.put("data_apresentacao", rs.getDate("data_apresentacao"));
        apresentacoes.add(r);
      }
    } catch(Exception e){ e.printStackTrace(); }
    req.setAttribute("coristas", coristas);
    req.setAttribute("apresentacoes", apresentacoes);
    req.getRequestDispatcher("/presencas.jsp").forward(req, resp);
  }

  protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    req.setCharacterEncoding("UTF-8");
    String action = req.getParameter("action");
    if("register".equals(action)){
      int coristaId = Integer.parseInt(req.getParameter("corista_id"));
      int apresentacaoId = Integer.parseInt(req.getParameter("apresentacao_id"));
      boolean presente = Boolean.parseBoolean(req.getParameter("presente"));
      String motivo = req.getParameter("motivo");
      try(Connection con = DBUtil.getConnection()){
        PreparedStatement ps = con.prepareStatement("INSERT INTO presenca(corista_id,apresentacao_id,presente,motivo_falta) VALUES(?,?,?,?)");
        ps.setInt(1, coristaId);
        ps.setInt(2, apresentacaoId);
        ps.setBoolean(3, presente);
        ps.setString(4, motivo);
        ps.executeUpdate();
      } catch(Exception e){ e.printStackTrace(); }
    }
    resp.sendRedirect("presencas");
  }
}
