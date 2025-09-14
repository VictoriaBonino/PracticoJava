<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <title>Sistema de Gestión de Salud - Java EE</title>
    <style>
        body { 
            font-family: system-ui, Arial, sans-serif; 
            margin: 2rem; 
            background: linear-gradient(135deg, #667eea 0%, #764ba2 100%);
            min-height: 100vh;
            display: flex;
            align-items: center;
            justify-content: center;
        }
        .container { 
            max-width: 1000px; 
            background: white;
            padding: 2rem;
            border-radius: 1rem;
            box-shadow: 0 10px 30px rgba(0,0,0,0.2);
        }
        h1 { 
            color: #333; 
            text-align: center;
            margin-bottom: 1rem;
        }
        .subtitle {
            text-align: center;
            color: #666;
            margin-bottom: 2rem;
            font-size: 1.1rem;
        }
        .menu {
            display: grid;
            grid-template-columns: repeat(auto-fit, minmax(300px, 1fr));
            gap: 1.5rem;
            margin-top: 2rem;
        }
        .menu-section {
            background: #f8f9fa;
            padding: 1.5rem;
            border-radius: 0.5rem;
            border-left: 4px solid #667eea;
        }
        .menu-section h2 {
            margin: 0 0 1rem 0;
            color: #667eea;
            font-size: 1.3rem;
        }
        .menu-item {
            display: block;
            background: white;
            padding: 1rem;
            border-radius: 0.5rem;
            text-decoration: none;
            color: #333;
            transition: all 0.3s ease;
            border: 2px solid transparent;
            margin-bottom: 0.5rem;
        }
        .menu-item:hover {
            background: #e9ecef;
            border-color: #667eea;
            transform: translateY(-2px);
        }
        .menu-item h3 {
            margin: 0 0 0.5rem 0;
            color: #333;
            font-size: 1.1rem;
        }
        .menu-item p {
            margin: 0;
            color: #666;
            font-size: 0.9rem;
        }
        .usuario { border-left: 4px solid #28a745; }
        .prestador { border-left: 4px solid #007bff; }
        .documento { border-left: 4px solid #dc3545; }
        .historia { border-left: 4px solid #ff9900; }
        .trabajadores { border-left: 4px solid #9000fff4; }
        .status {
            text-align: center;
            padding: 1rem;
            background: #d4edda;
            color: #155724;
            border-radius: 0.5rem;
            margin-bottom: 1rem;
        }
    </style>
</head>
<body>
<div class="container">
    <h1>🏥 Sistema de Gestión de Salud</h1>
    <p class="subtitle">
        Práctico 1 - Java EE con Jakarta EE 10<br>
        Gestión completa de Usuarios, Prestadores, Trabajadores, Historias Clinicas y Documentos Clínicos
    </p>
    
    <div class="menu">
        <!-- Sección Usuarios de Salud -->
        <div class="menu-section">
            <h2>👥 Usuarios de Salud</h2>
            <a href="${pageContext.request.contextPath}/usuarios" class="menu-item usuario">
                <h3>📋 Listar Usuarios</h3>
                <p>Ver todos los usuarios registrados en el sistema. Incluye búsqueda por número de usuario.</p>
            </a>
            <a href="${pageContext.request.contextPath}/usuarios/crear" class="menu-item usuario">
                <h3>➕ Crear Usuario</h3>
                <p>Registrar un nuevo usuario de salud con número de usuario, estado y observaciones.</p>
            </a>
        </div>

        <!-- Sección Prestadores -->
        <div class="menu-section">
            <h2>🏥 Prestadores de Salud</h2>
            <a href="${pageContext.request.contextPath}/prestadores" class="menu-item prestador">
                <h3>📋 Listar Prestadores</h3>
                <p>Ver todos los prestadores registrados. Incluye filtro por fecha de habilitación.</p>
            </a>
            <a href="${pageContext.request.contextPath}/prestadores/crear" class="menu-item prestador">
                <h3>➕ Crear Prestador</h3>
                <p>Registrar un nuevo prestador de salud con razón social, número de registro y fecha de habilitación.</p>
            </a>
        </div>

        <!-- Sección Documentos Clínicos -->
        <div class="menu-section">
            <h2>📄 Documentos Clínicos</h2>
            <a href="${pageContext.request.contextPath}/documentos" class="menu-item documento">
                <h3>📋 Listar Documentos</h3>
                <p>Ver todos los documentos clínicos. Incluye búsqueda por título del documento.</p>
            </a>
            <a href="${pageContext.request.contextPath}/documentos/crear" class="menu-item documento">
                <h3>➕ Crear Documento</h3>
                <p>Crear un nuevo documento clínico con título, descripción y fecha.</p>
            </a>
        </div>

         <!-- sección Historia Clínica -->
        <div class="menu-section">
            <h2>🩺 Historias Clínicas</h2>
            <a href="${pageContext.request.contextPath}/historias" class="menu-item historia">
                <h3>📋 Listar Historias</h3>
                <p>Ver todas las historias clínicas registradas. Incluye búsqueda por título o fecha.</p>
            </a>
            <a href="${pageContext.request.contextPath}/historias/crear" class="menu-item historia">
                <h3>➕ Crear Historia</h3>
                <p>Registrar una nueva historia clínica con título, descripción y fecha.</p>
            </a>
        </div>

         <!-- sección Trabajadores Salud -->
        <div class="menu-section">
            <h2>🧑‍🏭 Trabajadores de Salud</h2>
            <a href="${pageContext.request.contextPath}/trabajadores" class="menu-item trabajadores">
                <h3>📋 Listar Trabajadores</h3>
                <p>Ver todos los trabajadores registrados. Incluye búsqueda por documento.</p>
            </a>
            <a href="${pageContext.request.contextPath}/trabajadores/crear" class="menu-item trabajadores">
                <h3>➕ Crear Trabajador</h3>
                <p>Registrar un nuevo trabajador con nombre, apellido, documento y especialidad.</p>
            </a>
        </div>
    </div>
</div>
</body>
</html>
