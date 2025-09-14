<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Documentos Clínicos</title>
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
                <h1>Documentos Clínicos</h1>
                <a class="btn" href="${pageContext.request.contextPath}/documentos/crear">+ Nuevo</a>
            </div>

            <form method="get" action="${pageContext.request.contextPath}/documentos">
                <input name="q" placeholder="Buscar por título…" value="${fn:escapeXml(param.q)}"/>
                <button class="btn" type="submit" style="background:#2da44e;">Buscar</button>
                <a class="btn" href="${pageContext.request.contextPath}/">🏠 Inicio</a>
            </form>

            <table>
                <thead>
                    <tr><th>ID</th><th>Título</th><th>Fecha</th><th>Descripción</th></tr>
                </thead>
                <tbody>
                    <c:forEach var="d" items="${documentos}">
                        <tr>
                            <td>${d.id}</td>
                            <td>${fn:escapeXml(d.titulo)}</td>
                            <td><c:out value="${d.fecha}"/></td>
                            <td>${fn:escapeXml(d.descripcion)}</td>
                        </tr>
                    </c:forEach>
                    <c:if test="${empty documentos}">
                        <tr><td colspan="4">No hay documentos.</td></tr>
                    </c:if>
                </tbody>
            </table>
        </div>
    </body>
</html>
