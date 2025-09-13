<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Resultado</title></head>
<body>
    <h2>Resultado</h2>
    <p><%= request.getAttribute("mensaje") != null ? request.getAttribute("mensaje") : "" %></p>
    <a href="insertar.jsp">Volver</a> |
    <a href="ListarAnimalesServlet">Ver animales</a>
</body>
</html>
