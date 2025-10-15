<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
  List ags = (List) request.getAttribute("apresentacoes");
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"/><title>Agenda</title></head>
<body>
  <h2>Agenda de Apresentações</h2>
  <form action="agenda" method="post">
    <input type="hidden" name="action" value="create"/>
    Título: <input name="titulo" required/>
    Data (YYYY-MM-DD): <input name="data_apresentacao" required/>
    Local: <input name="local"/>
    <button type="submit">Adicionar</button>
  </form>

  <hr/>
  <table border="1" cellpadding="5">
    <tr><th>ID</th><th>Título</th><th>Data</th><th>Local</th><th>Ações</th></tr>
    <%
      if(ags != null){
        for(Object o : ags){
          java.util.Map row = (java.util.Map)o;
    %>
    <tr>
      <td><%=row.get("id")%></td>
      <td><%=row.get("titulo")%></td>
      <td><%=row.get("data_apresentacao")%></td>
      <td><%=row.get("local")%></td>
      <td>
        <form style="display:inline" action="agenda" method="post">
          <input type="hidden" name="action" value="delete"/>
          <input type="hidden" name="id" value="<%=row.get("id")%>"/>
          <button type="submit" onclick="return confirm('Excluir?')">Excluir</button>
        </form>
      </td>
    </tr>
    <%    }
      }
    %>
  </table>
  <p><a href="index.jsp">Voltar</a></p>
</body>
</html>
