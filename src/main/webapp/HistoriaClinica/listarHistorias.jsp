<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Historias Clínicas</title>
    <style>
        body { font-family: system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif; margin:2rem; }
        .container { max-width: 920px; margin:0 auto; }
        table { width:100%; border-collapse: collapse; margin-top:1rem; }
        th, td { border:1px solid #ddd; padding:.5rem .7rem; text-align:left; }
        th { background:#f6f8fa; }
        .toolbar { display:flex; justify-content:space-between; align-items:center; gap:.5rem; }
        input[type="text"] { padding:.45rem; border:1px solid #ccc; border-radius:.375rem; }
        a.btn, .btn { padding:.5rem .8rem; background:#1f6feb; color:#fff; border-radius:.5rem; text-decoration:none; }
    </style>
</head>
<body>
    <div class="container">
        <div class="toolbar">
            <h1>Historias Clínicas</h1>
            <a class="btn" href="${pageContext.request.contextPath}/historias/crear">+ Nuevo</a>
        </div>

        <form method="get" action="${pageContext.request.contextPath}/historias">
            <input name="q" placeholder="Buscar por paciente…" value="${fn:escapeXml(param.q)}"/>
            <button class="btn" type="submit" style="background:#2da44e;">Buscar</button>
            <a class="btn" href="${pageContext.request.contextPath}/">🏠 Inicio</a>
        </form>

        <table>
            <thead>
                <tr><th>ID</th><th>Paciente</th><th>Fecha Apertura</th><th>Última Actualización</th></tr>
            </thead>
            <tbody>
                <c:forEach var="h" items="${historias}">
                    <tr>
                        <td>${h.id}</td>
                        <td>${fn:escapeXml(h.paciente)}</td>
                        <td><c:out value="${h.fechaApertura}"/></td>
                        <td><c:out value="${h.fechaUltimaActualizacion}"/></td>
                    </tr>
                </c:forEach>
                <c:if test="${empty historias}">
                    <tr><td colspan="4">No hay historias clínicas.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
