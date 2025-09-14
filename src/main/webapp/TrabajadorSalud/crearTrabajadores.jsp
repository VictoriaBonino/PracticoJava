<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Nuevo Trabajador de Salud</title>
    <style>
        body { font-family: system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif; margin:2rem; background:#f0f4f8; }
        .container { max-width: 600px; margin:0 auto; background:#fff; padding:2rem; border-radius:8px; box-shadow:0 4px 10px rgba(0,0,0,0.1);}
        h2 { color:#003366; }
        label { display:block; margin-top:1rem; font-weight:600; color:#003366; }
        input[type="text"] { width:100%; padding:.5rem; margin-top:.2rem; border:1px solid #ccc; border-radius:5px; }
        input[type="submit"] { margin-top:1.5rem; padding:.6rem 1.2rem; background:#1f6feb; color:#fff; border:none; border-radius:5px; cursor:pointer; }
        a { display:inline-block; margin-top:1rem; color:#1f6feb; text-decoration:none; }
    </style>
</head>
<body>
    <div class="container">
        <h2>Agregar nuevo trabajador</h2>
        <form action="${pageContext.request.contextPath}/trabajadores/crear" method="post">
            <label>Nombre:</label>
            <input type="text" name="nombre" required>

            <label>Apellido:</label>
            <input type="text" name="apellido" required>

            <label>Documento:</label>
            <input type="text" name="documento" placeholder="No incluir puntos ni guiones ; Ejemplo: 52301205" required>

            <label>Especialidad:</label>
            <input type="text" name="especialidad" required>

            <input type="submit" value="Agregar">
        </form>
        <a href="${pageContext.request.contextPath}/trabajadores">← Volver al listado</a>
        <a class="btn" href="${pageContext.request.contextPath}/">🏠 Inicio</a>
    </div>
</body>
</html>
