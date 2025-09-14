<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<%@ taglib prefix="fn" uri="http://java.sun.com/jsp/jstl/functions" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Listado de Prestadores</title>
    <style>
        body { font-family: system-ui, Arial, sans-serif; margin: 2rem; }
        .container { max-width: 1000px; margin: 0 auto; }
        table { width: 100%; border-collapse: collapse; margin-top: 1rem; }
        th, td { padding: .5rem .75rem; border: 1px solid #ccc; text-align: left; }
        th { background: #f3f3f3; }
        .success { background: #e6ffed; border: 1px solid #b5e5c0; color: #276738; padding: .75rem 1rem; border-radius: .5rem; margin-bottom: 1rem; }
        .actions { margin-bottom: 1rem; display: flex; gap: 1rem; align-items: center; flex-wrap: wrap; }
        a.button { display: inline-block; padding: .5rem 1rem; background: #1f6feb; color: #fff; text-decoration: none; border-radius: .375rem; }
        a.button:hover { background: #1154b2; }
        .filter-section { background: #f8f9fa; padding: 1rem; border-radius: .5rem; margin-bottom: 1rem; }
        .filter-section h3 { margin-top: 0; margin-bottom: .5rem; color: #495057; }
        .filter-form { display: flex; gap: 1rem; align-items: center; flex-wrap: wrap; }
        .filter-form input[type="date"] { padding: .5rem; border: 1px solid #ccc; border-radius: .375rem; }
        .filter-form button { padding: .5rem 1rem; background: #28a745; color: #fff; border: none; border-radius: .375rem; cursor: pointer; }
        .filter-form button:hover { background: #218838; }
        .filter-form a { padding: .5rem 1rem; background: #6c757d; color: #fff; text-decoration: none; border-radius: .375rem; }
        .filter-form a:hover { background: #5a6268; }
        .filter-info { margin-top: .5rem; font-style: italic; color: #6c757d; }
        .no-results { text-align: center; padding: 2rem; color: #6c757d; }
    </style>
</head>
<body>
<div class="container">
    <h1>Prestadores de Salud</h1>

    <!-- Mensaje de éxito cuando se crea uno nuevo -->
    <c:if test="${param.creado == '1'}">
        <div class="success">✔ Prestador creado con éxito.</div>
    </c:if>

    <div class="actions">
        <a href="${pageContext.request.contextPath}/prestadores/crear" class="button">➕ Crear nuevo</a>
        <a href="${pageContext.request.contextPath}/" class="button" style="background: #6c757d;">🏠 Volver al Inicio</a>
    </div>

    <!-- Sección de filtros -->
    <div class="filter-section">
        <h3>🔍 Filtros de búsqueda</h3>
        <form class="filter-form" action="${pageContext.request.contextPath}/prestadores" method="get">
            <label>
                Fecha de habilitación:
                <input type="date" name="fecha" value="${param.fecha}" />
            </label>
            <button type="submit">Buscar por fecha</button>
            <a href="${pageContext.request.contextPath}/prestadores">Ver todos</a>
        </form>
        
        <c:if test="${not empty param.fecha}">
            <div class="filter-info">
                📅 Mostrando prestadores habilitados en: <strong>${param.fecha}</strong>
            </div>
        </c:if>
    </div>

    <c:choose>
        <c:when test="${empty prestadores}">
            <div class="no-results">
                <c:choose>
                    <c:when test="${not empty param.fecha}">
                        <p>❌ No se encontraron prestadores habilitados en la fecha seleccionada.</p>
                    </c:when>
                    <c:otherwise>
                        <p>📋 No hay prestadores registrados.</p>
                    </c:otherwise>
                </c:choose>
            </div>
        </c:when>
        <c:otherwise>
            <table>
                <thead>
                <tr>
                    <th>ID</th>
                    <th>Razón Social</th>
                    <th>Número de Registro</th>
                    <th>Fecha Habilitación</th>
                </tr>
                </thead>
                <tbody>
                <c:forEach var="p" items="${prestadores}">
                    <tr>
                        <td>${p.id}</td>
                        <td>${fn:escapeXml(p.razonSocial)}</td>
                        <td>${p.numeroRegistro}</td>
                        <td>${p.fechaHabilitacion}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
            
            <c:if test="${not empty prestadores}">
                <div style="margin-top: 1rem; text-align: center; color: #6c757d;">
                    📊 Total de prestadores: <strong>${fn:length(prestadores)}</strong>
                </div>
            </c:if>
        </c:otherwise>
    </c:choose>
</div>
</body>
</html>
