<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html>
<head>
    <title>Crear Usuario de Salud</title>
    <style>
        body { 
            font-family: system-ui, Arial, sans-serif; 
            margin: 2rem; 
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
        }
        .container { 
            max-width: 600px; 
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
        .form-group {
            margin-bottom: 1rem;
        }
        label {
            display: block;
            margin-bottom: 0.5rem;
            color: #333;
            font-weight: bold;
        }
        input, select, textarea {
            width: 100%;
            padding: 0.75rem;
            border: 1px solid #ddd;
            border-radius: 0.5rem;
            font-size: 1rem;
            box-sizing: border-box;
        }
        textarea {
            height: 100px;
            resize: vertical;
        }
        .btn {
            background: #667eea;
            color: white;
            padding: 0.75rem 1.5rem;
            border: none;
            border-radius: 0.5rem;
            cursor: pointer;
            font-size: 1rem;
            margin-right: 1rem;
        }
        .btn:hover {
            background: #5a6fd8;
        }
        .btn-secondary {
            background: #6c757d;
        }
        .btn-secondary:hover {
            background: #5a6268;
        }
        .error {
            background: #f8d7da;
            color: #721c24;
            padding: 1rem;
            border-radius: 0.5rem;
            margin-bottom: 1rem;
        }
        .actions {
            text-align: center;
            margin-top: 2rem;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>➕ Crear Usuario de Salud</h1>
    
    <c:if test="${not empty error}">
        <div class="error">
            <strong>Error:</strong> ${error}
        </div>
    </c:if>
    
    <form action="${pageContext.request.contextPath}/usuarios/crear" method="post">
        <div class="form-group">
            <label for="numeroUsuario">Número de Usuario *</label>
            <input type="text" id="numeroUsuario" name="numeroUsuario" required 
                   placeholder="Ej: USU001" maxlength="50">
        </div>
        
        <div class="form-group">
            <label for="estado">Estado *</label>
            <select id="estado" name="estado" required>
                <option value="">Seleccione un estado</option>
                <option value="ACTIVO">Activo</option>
                <option value="INACTIVO">Inactivo</option>
                <option value="SUSPENDIDO">Suspendido</option>
            </select>
        </div>
        
        <div class="form-group">
            <label for="observaciones">Observaciones</label>
            <textarea id="observaciones" name="observaciones" 
                      placeholder="Observaciones adicionales sobre el usuario..."></textarea>
        </div>
        
        <div class="actions">
            <button type="submit" class="btn">Crear Usuario</button>
            <a href="${pageContext.request.contextPath}/usuarios" class="btn btn-secondary">Cancelar</a>
        </div>
    </form>
    
    <div style="text-align: center; margin-top: 2rem;">
        <a href="${pageContext.request.contextPath}/" style="color: #667eea; text-decoration: none;">
            ← Volver al menú principal
        </a>
    </div>
</div>
</body>
</html>
