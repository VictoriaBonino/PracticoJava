<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Trabajadores de Salud</title>
    <style>
        body { font-family: system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif; margin:2rem; }
        .container { max-width: 920px; margin:0 auto; }
        table { width:100%; border-collapse: collapse; margin-top:1rem; }
        th, td { border:1px solid #ddd; padding:.5rem .7rem; text-align:left; }
        th { background:#f6f8fa; }
        .toolbar { display:flex; justify-content:space-between; align-items:center; gap:.5rem; }
        input[type="text"] { padding:.45rem; border:1px solid #ccc; border-radius:.375rem; }
        a.btn, .btn { padding:.5rem .8rem; background:#1f6feb; color:#fff; border-radius:.5rem; text-decoration:none; }
        .btn-green { background:#2da44e; }
    </style>
</head>
<body>
    <div class="container">
        <div class="toolbar">
            <h1>Trabajadores de Salud</h1>
            <a class="btn" href="${pageContext.request.contextPath}/trabajadores/crear">+ Nuevo</a>
        </div>

        <form method="get" action="${pageContext.request.contextPath}/trabajadores" style="margin-top:1rem; display:flex; gap:.5rem; align-items:center;">
            <input name="q" placeholder="Buscar por documento…" value="${fn:escapeXml(param.q)}"/>
            <button class="btn btn-green" type="submit">Buscar</button>
            <a class="btn" href="${pageContext.request.contextPath}/">🏠 Inicio</a>
        </form>

        <table>
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Nombre</th>
                    <th>Apellido</th>
                    <th>Documento</th>
                    <th>Especialidad</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="t" items="${trabajadores}">
                    <tr>
                        <td>${t.id}</td>
                        <td>${fn:escapeXml(t.nombre)}</td>
                        <td>${fn:escapeXml(t.apellido)}</td>
                        <td>${fn:escapeXml(t.documento)}</td>
                        <td>${fn:escapeXml(t.especialidad)}</td>
                    </tr>
                </c:forEach>
                <c:if test="${empty trabajadores}">
                    <tr><td colspan="5">No hay trabajadores registrados.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
