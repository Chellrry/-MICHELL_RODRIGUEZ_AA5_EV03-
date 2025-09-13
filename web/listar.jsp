<%@ page contentType="text/html;charset=UTF-8" import="java.util.List, com.fundacion.model.Animal" %>
<!DOCTYPE html>
<html>
<head><meta charset="UTF-8"><title>Lista de Animales</title></head>
<body>
    <h2>Lista de animales</h2>
    <table border="1" cellpadding="6">
        <tr>
            <th>ID</th><th>Nombre</th><th>Especie</th><th>Raza</th><th>Edad</th><th>Sexo</th><th>Fecha</th><th>Estado</th>
        </tr>
        <%
            List<Animal> lista = (List<Animal>) request.getAttribute("animales");
            if (lista != null) {
                for (Animal a : lista) {
        %>
        <tr>
            <td><%= a.getId() %></td>
            <td><%= a.getNombre() %></td>
            <td><%= a.getEspecie() %></td>
            <td><%= a.getRaza() %></td>
            <td><%= a.getEdad() %></td>
            <td><%= a.getSexo() %></td>
            <td><%= a.getFechaIngreso() %></td>
            <td><%= a.getEstado() %></td>
        </tr>
        <%
                }
            }
        %>
    </table>
    <a href="insertar.jsp">Insertar nuevo</a>
</body>
</html>
