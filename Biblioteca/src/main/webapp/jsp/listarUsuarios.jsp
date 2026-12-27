<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<c:url var="urlModulo" value="/GestionarUsuariosController">
    <c:param name="ruta" value="moduloGestionarUsuarios"/>
</c:url>
<c:url var="urlNuevo" value="/GestionarUsuariosController">
    <c:param name="ruta" value="nuevo"/>
</c:url>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>BiblioWeb – Gestión de usuarios</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/jsp/gestionReservas.jsp">BiblioWeb</a>
        <span class="navbar-text text-white">
            <c:out value="${sessionScope.usuario.nombre} ${sessionScope.usuario.apellido}"/>
            (<c:out value="${sessionScope.rol}"/>)
        </span>
    </div>
</nav>

<div class="container mt-4">
    <div class="d-flex justify-content-between align-items-center mb-3">
        <h1 class="h3 mb-0">Gestión de usuarios</h1>
        <a class="btn btn-primary" href="${urlNuevo}">Nuevo</a>
    </div>

    <%-- Mensaje enviado por el servlet (por ejemplo, "Usuario registrado correctamente") --%>
    <c:if test="${not empty mensaje}">
        <div class="alert alert-success" role="alert">
            <c:out value="${mensaje}"/>
        </div>
    </c:if>

    <%-- CU14, excepción 1a: el bibliotecario intentó eliminar su propia cuenta --%>
    <c:if test="${not empty error}">
        <div class="alert alert-danger" role="alert">
            <c:out value="${error}"/>
        </div>
    </c:if>

    <%-- CU14, paso 2: confirmación de borrado --%>
    <c:if test="${not empty personaAEliminar}">
        <div class="alert alert-warning" role="alert">
            <p class="mb-2">
                <strong>¿Está seguro de eliminar el registro?</strong><br>
                <c:out value="${personaAEliminar.id} – ${personaAEliminar.nombre} ${personaAEliminar.apellido} (${personaAEliminar.correo})"/>
            </p>
            <form method="post" action="${pageContext.request.contextPath}/GestionarUsuariosController" class="d-inline">
                <input type="hidden" name="ruta" value="eliminar">
                <input type="hidden" name="id" value="<c:out value='${personaAEliminar.id}'/>">
                <input type="hidden" name="confirmado" value="si">
                <button type="submit" class="btn btn-danger btn-sm">Confirmar</button>
            </form>
            <a class="btn btn-secondary btn-sm" href="${urlModulo}">Cancelar</a>
        </div>
    </c:if>

    <table class="table table-striped table-hover align-middle">
        <thead class="table-light">
        <tr>
            <th>Id</th>
            <th>Nombre</th>
            <th>Apellido</th>
            <th>Correo electrónico</th>
            <th class="text-end">Acciones</th>
        </tr>
        </thead>
        <tbody>
        <c:forEach var="persona" items="${personas}">
            <c:url var="urlActualizar" value="/GestionarUsuariosController">
                <c:param name="ruta" value="actualizar"/>
                <c:param name="id" value="${persona.id}"/>
            </c:url>
            <c:url var="urlBorrar" value="/GestionarUsuariosController">
                <c:param name="ruta" value="eliminar"/>
                <c:param name="id" value="${persona.id}"/>
            </c:url>
            <tr>
                <td><c:out value="${persona.id}"/></td>
                <td><c:out value="${persona.nombre}"/></td>
                <td><c:out value="${persona.apellido}"/></td>
                <td><c:out value="${persona.correo}"/></td>
                <td class="text-end">
                    <a class="btn btn-outline-primary btn-sm" href="${urlActualizar}">Actualizar</a>
                    <%-- Su propia cuenta no se puede borrar --%>
                    <c:choose>
                        <c:when test="${persona.id eq sessionScope.usuario.id}">
                            <button type="button" class="btn btn-outline-secondary btn-sm" disabled
                                    title="No puede eliminar su propia cuenta">Borrar</button>
                        </c:when>
                        <c:otherwise>
                            <a class="btn btn-outline-danger btn-sm" href="${urlBorrar}">Borrar</a>
                        </c:otherwise>
                    </c:choose>
                </td>
            </tr>
        </c:forEach>
        <c:if test="${empty personas}">
            <tr>
                <td colspan="5" class="text-center text-muted">No hay usuarios registrados.</td>
            </tr>
        </c:if>
        </tbody>
    </table>
</div>
</body>
</html>
