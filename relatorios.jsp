<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
  List rel = (List) request.getAttribute("relatorio");
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"/><title>Relatórios</title></head>
<body>
  <h2>Relatório de Presenças</h2>
  <table border="1" cellpadding="5">
    <tr><th>Apresentação</th><th>Corista</th><th>Presente</th><th>Motivo</th></tr>
    <% if(rel!=null){
         for(Object o: rel){
           java.util.Map r = (java.util.Map)o;
    %>
    <tr>
      <td><%=r.get("titulo")%> - <%=r.get("data_apresentacao")%></td>
      <td><%=r.get("nome")%></td>
      <td><%=r.get("presente")%></td>
      <td><%=r.get("motivo_falta")%></td>
    </tr>
    <%     }
       }
    %>
  </table>
  <p><a href="index.jsp">Voltar</a></p>
</body>
</html>
