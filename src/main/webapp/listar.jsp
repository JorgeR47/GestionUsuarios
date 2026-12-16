<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Personas - Gestión de Usuarios</title>
<link rel="stylesheet" href="css/estilos.css">
</head>
<body>
	<header class="encabezado">
		<a href="listar">Gestión de Usuarios</a>
	</header>

	<main class="contenido">
		<div class="barra">
			<h1>Personas</h1>
			<a class="boton" href="CrearPersona">Nueva persona</a>
		</div>

		<div class="tabla-contenedor">
			<table class="tabla">
				<thead>
					<tr>
						<th>Id</th>
						<th>Cédula</th>
						<th>Nombre</th>
						<th>Apellido</th>
						<th>Acciones</th>
					</tr>
				</thead>
				<tbody>
					<c:forEach var="p" items="${prueba}">
						<tr>
							<td>${p.id}</td>
							<td>${p.cedula}</td>
							<td>${p.nombre}</td>
							<td>${p.apellido}</td>
							<td class="acciones">
								<a class="boton boton-secundario boton-chico" href="ActualizarPersona?id=${p.id}">Editar</a>
								<a class="boton boton-peligro boton-chico" href="EliminarPersona?id=${p.id}"
									onclick="return confirm('¿Eliminar esta persona?');">Eliminar</a>
							</td>
						</tr>
					</c:forEach>
					<c:if test="${empty prueba}">
						<tr>
							<td class="vacio" colspan="5">Todavía no hay personas registradas.</td>
						</tr>
					</c:if>
				</tbody>
			</table>
		</div>
	</main>
</body>
</html>