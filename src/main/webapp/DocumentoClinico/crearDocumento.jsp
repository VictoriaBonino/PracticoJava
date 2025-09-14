<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Crear Documento Clínico</title>
    <style>
        body { font-family: system-ui,-apple-system,Segoe UI,Roboto,Arial,sans-serif; margin:2rem; }
        .container { max-width: 680px; margin:0 auto; }
        .alert { background:#ffe5e5; color:#900; padding:.75rem 1rem; border:1px solid #f5b5b5; border-radius:.5rem; margin-bottom:1rem; }
        .field { margin-bottom:1rem; display:flex; flex-direction:column; }
        label { font-weight:600; margin-bottom:.25rem; }
        input[type="text"], input[type="date"], textarea { padding:.5rem; border:1px solid #ccc; border-radius:.375rem; }
        textarea { min-height:120px; }
        .actions { display:flex; gap:.5rem; align-items:center; }
        button { padding:.6rem 1rem; border:0; background:#1f6feb; color:#fff; border-radius:.5rem; cursor:pointer; }
        a { text-decoration:none; color:#1f6feb; }
    </style>
</head>
    <body>
        <div class="container">
            <h1>Nuevo Documento Clínico</h1>

            <c:if test="${not empty error}">
                <div class="alert"><strong>Error:</strong> ${fn:escapeXml(error)}</div>
            </c:if>

            <form action="${pageContext.request.contextPath}/documentos/crear" method="post" accept-charset="UTF-8">
                <div class="field">
                    <label for="titulo">Título</label>
                    <input id="titulo" name="titulo" required maxlength="120" value="${fn:escapeXml(param.titulo)}"/>
                </div>

                <div class="field">
                    <label for="descripcion">Descripción</label>
                    <textarea id="descripcion" name="descripcion" required maxlength="2000">${fn:escapeXml(param.descripcion)}</textarea>
                </div>

                <div class="field">
                    <label for="fecha">Fecha</label>
                    <input type="date" id="fecha" name="fecha" value="${fn:escapeXml(param.fecha)}"/>
                </div>

                <div class="actions">
                    <button type="submit">Crear</button>
                    <a href="${pageContext.request.contextPath}/documentos">Volver al listado</a>
                    <a href="${pageContext.request.contextPath}/" style="background:#6c757d;color:#fff;padding:.6rem 1rem;border-radius:.5rem;">🏠 Inicio</a>
                </div>
            </form>
        </div>
    </body>
</html>
