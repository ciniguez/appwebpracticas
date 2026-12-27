<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url var="urlModulo" value="/GestionarUsuariosController">
    <c:param name="ruta" value="moduloGestionarUsuarios"/>
</c:url>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>BiblioWeb – Nuevo usuario</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <span class="navbar-brand">BiblioWeb</span>
        <span class="navbar-text text-white">
            <c:out value="${sessionScope.usuario.nombre} ${sessionScope.usuario.apellido}"/>
            (<c:out value="${sessionScope.rol}"/>)
        </span>
    </div>
</nav>

<div class="container mt-4" style="max-width: 600px;">
    <h1 class="h3 mb-3">Nuevo usuario</h1>

    <%-- CU12, excepción 4a: "Correo duplicado" --%>
    <c:if test="${not empty mensaje}">
        <div class="alert alert-danger" role="alert">
            <c:out value="${mensaje}"/>
        </div>
    </c:if>

    <form method="post" action="${pageContext.request.contextPath}/GestionarUsuariosController">
        <input type="hidden" name="ruta" value="guardar">
        <div class="mb-3">
            <label for="cedula" class="form-label">Cédula</label>
            <input type="text" class="form-control" id="cedula" name="cedula"
                   value="<c:out value='${persona.cedula}'/>"
                   inputmode="numeric" pattern="[0-9]{10}" maxlength="10"
                   title="La cédula debe tener 10 dígitos" required>
        </div>
        <div class="mb-3">
            <label for="nombre" class="form-label">Nombre</label>
            <input type="text" class="form-control" id="nombre" name="nombre"
                   value="<c:out value='${persona.nombre}'/>" required>
        </div>
        <div class="mb-3">
            <label for="apellido" class="form-label">Apellido</label>
            <input type="text" class="form-control" id="apellido" name="apellido"
                   value="<c:out value='${persona.apellido}'/>" required>
        </div>
        <div class="mb-3">
            <label for="contrasena" class="form-label">Contraseña</label>
            <input type="password" class="form-control" id="contrasena" name="contrasena" required>
        </div>
        <div class="mb-3">
            <label for="correo" class="form-label">Correo electrónico</label>
            <input type="email" class="form-control ${not empty mensaje ? 'is-invalid' : ''}" id="correo" name="correo"
                   value="<c:out value='${persona.correo}'/>" required>
        </div>
        <button type="submit" class="btn btn-primary">Guardar</button>
        <a class="btn btn-secondary" href="${urlModulo}">Cancelar</a>
    </form>
</div>
</body>
</html>
