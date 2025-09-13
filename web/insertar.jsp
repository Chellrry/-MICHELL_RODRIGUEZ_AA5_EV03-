<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Registrar Animal</title>
    <style>
        body { font-family: Arial, sans-serif; background:#f4f6f9; margin:0; padding:20px; }
        .container { max-width:600px; margin:30px auto; background:#fff; padding:28px; border-radius:10px; box-shadow:0 4px 12px rgba(0,0,0,0.08); }
        h2 { text-align:center; color:#2b3fa5; margin-bottom:20px; }
        .form-group { margin-bottom:16px; }
        label { display:block; font-weight:600; margin-bottom:6px; }
        input, select { width:100%; padding:10px; border-radius:6px; border:1px solid #cfcfcf; font-size:14px; }
        input[type=submit] { background:#2b3fa5; color:#fff; border:none; padding:12px; border-radius:8px; cursor:pointer; margin-top:10px; }
    </style>
</head>
<body>
<div class="container">
    <h2>Registrar Animal</h2>
    <form action="InsertarAnimalServlet" method="post">
        <div class="form-group">
            <label for="nombre">Nombre</label>
            <input id="nombre" name="nombre" required>
        </div>
        <div class="form-group">
            <label for="especie">Especie</label>
            <input id="especie" name="especie" required>
        </div>
        <div class="form-group">
            <label for="raza">Raza</label>
            <input id="raza" name="raza">
        </div>
        <div class="form-group">
            <label for="edad">Edad</label>
            <input id="edad" name="edad" type="number" min="0">
        </div>
        <div class="form-group">
            <label for="sexo">Sexo</label>
            <input id="sexo" name="sexo">
        </div>
        <div class="form-group">
            <label for="fechaIngreso">Fecha de ingreso</label>
            <input id="fechaIngreso" name="fechaIngreso" type="date">
        </div>
        <div class="form-group">
            <label for="estado">Estado</label>
            <input id="estado" name="estado">
        </div>
        <input type="submit" value="Guardar">
    </form>
</div>
</body>
</html>
