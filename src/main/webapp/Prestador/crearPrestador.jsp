<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Crear Prestador</title>
    <style>
        body { font-family: system-ui, -apple-system, Segoe UI, Roboto, Arial, sans-serif; margin: 2rem; }
        .container { max-width: 640px; margin: 0 auto; }
        .alert { background: #ffe5e5; color: #900; padding: .75rem 1rem; border: 1px solid #f5b5b5; border-radius: .5rem; margin-bottom: 1rem; }
        .field { margin-bottom: 1rem; display: flex; flex-direction: column; }
        label { font-weight: 600; margin-bottom: .25rem; }
        input[type="text"], input[type="number"], input[type="date"] { padding: .5rem; border: 1px solid #ccc; border-radius: .375rem; }
        .actions { display: flex; gap: .5rem; align-items: center; }
        button { padding: .6rem 1rem; border: 0; background: #1f6feb; color: #fff; border-radius: .5rem; cursor: pointer; }
        a { text-decoration: none; color: #1f6feb; }
    </style>
</head>
<body>
<div class="container">
    <h1>Nuevo Prestador de Salud</h1>

    <!-- Mensaje de error -->
    <c:if test="${not empty error}">
        <div class="alert">
            <strong>Error:</strong> ${fn:escapeXml(error)}
        </div>
    </c:if>

    <form action="${pageContext.request.contextPath}/prestadores/crear" method="post" accept-charset="UTF-8">
        <div class="field">
            <label for="razonSocial">Razón Social</label>
            <input type="text" id="razonSocial" name="razonSocial"
                   required minlength="3"
                   value="${fn:escapeXml(razonSocial)}" />
        </div>

        <div class="field">
            <label for="numeroRegistro">Número de Registro</label>
            <input type="number" id="numeroRegistro" name="numeroRegistro"
                   required min="1"
                   value="${fn:escapeXml(numeroRegistro)}" />
        </div>

        <div class="field">
            <label for="fechaRegistro">Fecha de Registro (yyyy-MM-dd)</label>
            <input type="date" id="fechaRegistro" name="fechaRegistro"
                   required
                   value="${fn:escapeXml(fechaRegistro)}" />
        </div>

        <div class="actions">
            <button type="submit">Crear</button>
            <a href="${pageContext.request.contextPath}/prestadores">Volver al listado</a>
            <a href="${pageContext.request.contextPath}/" style="background: #6c757d; color: #fff; padding: .6rem 1rem; border-radius: .5rem;">🏠 Volver al Inicio</a>
        </div>
    </form>
</div>
</body>
</html>