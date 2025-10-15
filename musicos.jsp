<%@ page import="java.util.List"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"%>
<%
  List musicos = (List) request.getAttribute("musicos");
%>
<!DOCTYPE html>
<html>
<head><meta charset="utf-8"/><title>Músicos</title></head>
<body>
  <h2>Músicos</h2>
  <form action="musicos" method="post">
    <input type="hidden" name="action" value="create"/>
    Nome: <input name="nome" required/>
    Instrumento: <input name="instrumento"/>
    Contato: <input name="contato"/>
    <button type="submit">Adicionar</button>
  </form>

  <hr/>
  <table border="1" cellpadding="5">
    <tr><th>ID</th><th>Nome</th><th>Instrumento</th><th>Contato</th><th>Ações</th></tr>
    <%
      if(musicos != null){
        for(Object o : musicos){
          java.util.Map row = (java.util.Map)o;
    %>
    <tr>
      <td><%=row.get("id")%></td>
      <td><%=row.get("nome")%></td>
      <td><%=row.get("instrumento")%></td>
      <td><%=row.get("contato")%></td>
      <td>
        <form style="display:inline" action="musicos" method="post">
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
