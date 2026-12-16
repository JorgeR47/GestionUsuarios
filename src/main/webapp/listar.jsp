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
	<h1>Gesion Usuarios</h1>

	<a href="CrearPersona"> Nueva Persona</a>
	<table border="1">

		<thead>
			<tr>
				<td>Id</td>
				<td>Cedula</td>
				<td>Nombre</td>
				<td>Apellido</td>
				<td>Acciones</td>
			</tr>
		</thead>

		<tbody>

			<c:forEach var="p" items="${prueba}">
				<tr>
					<td>${p.id}</td>
					<td>${p.cedula}</td>
					<td>${p.nombre}</td>
					<td>${p.apellido}</td>
					<td><a href="ActualizarPersona?id=${p.id}"> Editar </a>/ <a href="EliminarPersona?id=${p.id}"> Eliminar </a></td>
				</tr>
			</c:forEach>


		</tbody>

	</table>
</body>
</html>