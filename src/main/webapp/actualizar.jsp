<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html lang="es">
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Editar persona - Gestión de Usuarios</title>
<link rel="stylesheet" href="css/estilos.css">
</head>
<body>
	<header class="encabezado">
		<a href="listar">Gestión de Usuarios</a>
	</header>

	<main class="contenido contenido-angosto">
		<div class="barra">
			<h1>Editar usuario</h1>
		</div>
		<c:if test="${not empty error}">
			<p class="error">${error}</p>
		</c:if>
		<form class="formulario" method="POST" action="ActualizarPersona">
			<div class="campo">
				<label for="id">Id</label> <input type="text" id="id" name="id"
					value="${persona.id}" readonly>
			</div>

			<div class="campo">
				<label for="cedula">Cédula</label> <input type="text" id="cedula"
					name="cedula" value="${persona.cedula}" required
					pattern="[0-9]{10}" maxlength="10"
					title="La cédula debe tener exactamente 10 dígitos">
			</div>

			<div class="campo">
				<label for="nombre">Nombre</label> <input type="text" id="nombre"
					name="nombre" value="${persona.nombre}" required minlength="2"
					maxlength="50" pattern="[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]{2,50}"
					title="Solo letras y espacios">
			</div>

			<div class="campo">
				<label for="apellido">Apellido</label> <input type="text"
					id="apellido" name="apellido" value="${persona.apellido}" required
					minlength="2" maxlength="50"
					pattern="[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]{2,50}"
					title="Solo letras y espacios">
			</div>

			<div class="botones">
				<input class="boton" type="submit" value="Guardar"> <a
					class="boton boton-secundario" href="listar">Cancelar</a>
			</div>
		</form>
	</main>
</body>
</html>
