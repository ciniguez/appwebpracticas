<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Servlet</h1>
	<p>Auto: ${auto.marca}</p>

	<h1>Impimir carros</h1>

	<table border="1">
		<thead>
			<tr>
				<th>Id</th>
				<th>Marca</th>
				<th>Año</th>
			</tr>
		</thead>
		<tbody>
			<c:forEach var="pepita" items="${wachiturro}">
				<tr>
					<td>${pepita.id}</td>
					<td>${pepita.marca}</td>
					<td>${pepita.anio}</td>
				</tr>
			</c:forEach>

		</tbody>
	</table>

</body>
</html>