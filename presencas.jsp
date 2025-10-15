<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
  List coristas = (List) request.getAttribute("coristas");
  List apresentacoes = (List) request.getAttribute("apresentacoes");
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"/><title>Presenças</title></head>
<body>
  <h2>Registrar Presenças</h2>
  <form action="presencas" method="post">
    <input type="hidden" name="action" value="register"/>
    Corista:
    <select name="corista_id">
    <% for(Object o: coristas){ java.util.Map r=(java.util.Map)o; %>
      <option value="<%=r.get("id")%>"><%=r.get("nome")%></option>
    <% } %>
    </select>
    Apresentação:
    <select name="apresentacao_id">
    <% for(Object o: apresentacoes){ java.util.Map r=(java.util.Map)o; %>
      <option value="<%=r.get("id")%>"><%=r.get("titulo")%> - <%=r.get("data_apresentacao")%></option>
    <% } %>
    </select>
    Presente?
    <select name="presente">
      <option value="true">Sim</option>
      <option value="false">Não</option>
    </select>
    Motivo falta: <input name="motivo"/>
    <button type="submit">Registrar</button>
  </form>

  <p><a href="index.jsp">Voltar</a></p>
</body>
</html>
