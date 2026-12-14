<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Actualizar</title>
</head>
<body>

<h1>Gestion de Usuarios - Actualizar</h1>

<form method="POST" action="ActualizarPersona">
	<label for="id">Id:</label>
	<input type="text" id="id" name="id" value="${persona.id}" readonly><br><br>
	
	<label for="cedula">Cedula:</label>
	<input type="text" id="cedula" name="cedula" value="${persona.cedula}" ><br><br>
	
	<label for="nombre">Nombre:</label>
	<input type="text" id="nombre" name="nombre" value="${persona.nombre}" ><br><br>
	
	<label for="apellido">Apellido:</label>
	<input type="text" id="apellido" name="apellido" value="${persona.apellido}" ><br><br>
	
	<input type="submit" value="Guardar"/>
	

</form>
</body>
</html>