package org.example;

import javax.servlet.*;
import javax.servlet.http.*;
import java.io.IOException;
import java.sql.*;
import java.util.*;

public class RelatorioServlet extends HttpServlet {
  protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
    List<Map<String,Object>> rel = new ArrayList<>();
    String sql = """SELECT a.titulo, a.data_apresentacao, c.nome, p.presente, p.motivo_falta
                   FROM presenca p
                   JOIN corista c ON p.corista_id = c.id
                   JOIN apresentacao a ON p.apresentacao_id = a.id
                   ORDER BY a.data_apresentacao DESC""";
    try(Connection con = DBUtil.getConnection()){
      Statement st = con.createStatement();
      ResultSet rs = st.executeQuery(sql);
      while(rs.next()){
        Map<String,Object> r = new HashMap<>();
        r.put("titulo", rs.getString("titulo"));
        r.put("data_apresentacao", rs.getDate("data_apresentacao"));
        r.put("nome", rs.getString("nome"));
        r.put("presente", rs.getBoolean("presente"));
        r.put("motivo_falta", rs.getString("motivo_falta"));
        rel.add(r);
      }
    } catch(Exception e){ e.printStackTrace(); }
    req.setAttribute("relatorio", rel);
    req.getRequestDispatcher("/relatorios.jsp").forward(req, resp);
  }
}
