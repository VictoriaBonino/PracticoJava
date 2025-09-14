<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Listado de Usuarios de Salud</title>
    <style>
        body { 
            font-family: system-ui, Arial, sans-serif; 
            margin: 2rem; 
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .container { 
            max-width: 1000px; 
            background: white;
            padding: 2rem;
            border-radius: 1rem;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
            margin: 0 auto;
        }
        h1 { 
            color: #333; 
            text-align: center;
            margin-bottom: 2rem;
        }
        .search-box {
            background: #f8f9fa;
            padding: 1.5rem;
            border-radius: 0.5rem;
            margin-bottom: 2rem;
        }
        .search-form {
            display: flex;
            gap: 1rem;
            align-items: center;
        }
        .search-input {
            flex: 1;
            padding: 0.75rem;
            border: 1px solid #ddd;
            border-radius: 0.5rem;
            font-size: 1rem;
        }
        .btn {
            background: #667eea;
            color: white;
            padding: 0.75rem 1.5rem;
            border: none;
            border-radius: 0.5rem;
            cursor: pointer;
            font-size: 1rem;
            text-decoration: none;
            display: inline-block;
        }
        .btn:hover {
            background: #5a6fd8;
        }
        .btn-success {
            background: #28a745;
        }
        .btn-success:hover {
            background: #218838;
        }
        table {
            width: 100%;
            border-collapse: collapse;
            margin-top: 1rem;
        }
        th, td {
            padding: 1rem;
            text-align: left;
            border-bottom: 1px solid #ddd;
        }
        th {
            background: #f8f9fa;
            font-weight: bold;
            color: #333;
        }
        tr:hover {
            background: #f8f9fa;
        }
        .status-active { color: #28a745; font-weight: bold; }
        .status-inactive { color: #dc3545; font-weight: bold; }
        .status-suspended { color: #ffc107; font-weight: bold; }
        .actions {
            text-align: center;
            margin-top: 2rem;
        }
        .empty-message {
            text-align: center;
            padding: 2rem;
            color: #666;
            font-style: italic;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>👥 Listado de Usuarios de Salud</h1>
    
    <div class="search-box">
        <form class="search-form" action="${pageContext.request.contextPath}/usuarios" method="get">
            <input type="text" name="q" value="${q}" placeholder="Buscar por número de usuario..." 
                   class="search-input">
            <button type="submit" class="btn">🔍 Buscar</button>
            <a href="${pageContext.request.contextPath}/usuarios" class="btn">📋 Ver Todos</a>
        </form>
    </div>
    
    <c:if test="${not empty usuarios}">
        <table>
            <thead>
                <tr>
                    <th>Número de Usuario</th>
                    <th>Fecha de Alta</th>
                    <th>Estado</th>
                    <th>Observaciones</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="usuario" items="${usuarios}">
                    <tr>
                        <td><strong>${usuario.numeroUsuario}</strong></td>
                        <td>${usuario.fechaAlta}</td>
                        <td>
                            <span class="status-${usuario.estado.toString().toLowerCase()}">
                                ${usuario.estado}
                            </span>
                        </td>
                        <td>${usuario.observaciones}</td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
    </c:if>
    
    <c:if test="${empty usuarios}">
        <div class="empty-message">
            <h3>No se encontraron usuarios</h3>
            <p>No hay usuarios registrados en el sistema.</p>
        </div>
    </c:if>
    
    <div class="actions">
        <a href="${pageContext.request.contextPath}/usuarios/crear" class="btn btn-success">➕ Crear Nuevo Usuario</a>
        <a href="${pageContext.request.contextPath}/" class="btn">🏠 Menú Principal</a>
    </div>
</div>
</body>
</html>
