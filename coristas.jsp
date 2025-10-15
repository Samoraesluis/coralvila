<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
  List coristas = (List) request.getAttribute("coristas");
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"/><title>Coristas</title></head>
<body>
  <h2>Coristas</h2>
  <form action="coristas" method="post">
    <input type="hidden" name="action" value="create"/>
    Nome: <input name="nome" required/>
    Email: <input name="email"/>
    Telefone: <input name="telefone"/>
    Instrumento: <input name="instrumento"/>
    <button type="submit">Adicionar</button>
  </form>

  <hr/>
  <table border="1" cellpadding="5">
    <tr><th>ID</th><th>Nome</th><th>Email</th><th>Telefone</th><th>Instrumento</th><th>Ações</th></tr>
    <%
      if(coristas != null){
        for(Object o : coristas){
          java.util.Map row = (java.util.Map)o;
    %>
    <tr>
      <td><%=row.get("id")%></td>
      <td><%=row.get("nome")%></td>
      <td><%=row.get("email")%></td>
      <td><%=row.get("telefone")%></td>
      <td><%=row.get("instrumento")%></td>
      <td>
        <form style="display:inline" action="coristas" method="post">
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
