<%@ page contentType="text/html;charset=UTF-8" pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html lang="es">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>BiblioWeb – Iniciar sesión</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-light">
<div class="container">
    <div class="row justify-content-center mt-5">
        <div class="col-sm-10 col-md-6 col-lg-4">
            <div class="card shadow-sm">
                <div class="card-body p-4">
                    <h1 class="h4 mb-4 text-center">Iniciar sesión</h1>
                    <div>
                    <ul>
                    <li>USUARIO: luis@biblioweb.ec / luis123</li>
                    <li>BIBLIOTECARIO: marta@biblioweb.ec / marta123</li>
                    </ul>
                    
                    </div>

                    <%-- 4a. Mensaje de error genérico enviado por el servlet --%>
                    <c:if test="${not empty mensaje}">
                        <div class="alert alert-danger" role="alert">
                            <c:out value="${mensaje}"/>
                        </div>
                    </c:if>

                    <form method="post"
                          action="${pageContext.request.contextPath}/AutenticacionController?ruta=ingresar">
                        <div class="mb-3">
                            <label for="correo" class="form-label">Correo</label>
                            <input type="email" class="form-control" id="correo" name="correo"
                                   value="<c:out value='${correo}'/>" required autofocus>
                        </div>
                        <div class="mb-3">
                            <label for="clave" class="form-label">Contraseña</label>
                            <input type="password" class="form-control" id="clave" name="clave" required>
                        </div>
                        <button type="submit" class="btn btn-primary w-100">Ingresar</button>
                    </form>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
