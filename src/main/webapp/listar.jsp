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
	<h1>GESTION DE USUARIOS - LISTAR</h1>
	<a href="">Nueva Persona</a>
	<table>
		<thead>
			<tr>
				<th>Id</th>
				<th>Cedula</th>
				<th>Nombre</th>
				<th>Apellido</th>
				
				<th>Acciones</th>

			</tr>

		</thead>

		<tbody>
			<!--   c:forEach items="${personas}" var="persona"> -->
			<c:forEach items="${personas}" var="p">
				<tr>
					<td>${p.id}</td> <!-- no uso Setters xq tiene referencia al JavaBeans, por debajo si los utiliza. ES DINAMICO -->
					<td>${p.cedula}</td>
					<td>${p.nombre}</td>
					<td>${p.apellido}</td>
					<td><a href="/ActualizarPersona?id=${p.id}">Editar </a> | <a href="/EliminarPersona?id=${p.id}">Eliminar </a></td>
				</tr>
			</c:forEach>
		</tbody>

	</table>
</body>
</html>