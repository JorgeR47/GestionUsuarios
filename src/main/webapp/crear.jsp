<%@ page language="java" contentType="text/html; charset=UTF-8"
	pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="jakarta.tags.core"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<meta name="viewport" content="width=device-width, initial-scale=1">
<title>Insert title here</title>
<link rel="stylesheet" href="css/estilos.css">
</head>
<body>
	<header class="encabezado">
		<a href="listar">Gestión de Usuarios</a>
	</header>

	<main class="contenido contenido-angosto">
		<div class="barra">
			<h1>Registrar Usuario</h1>
		</div>
		<c:if test="${not empty error}">
			<p class="error">${error}</p>
		</c:if>
		<form class="formulario" method="POST" action="CrearPersona">
			<div class="campo">
				<label for="cedula">Cédula: </label> <input type="text"
					name="cedula" id="cedula" value="${persona.cedula}" required
					pattern="[0-9]{10}" maxlength="10"
					title="La cédula debe tener exactamente 10 dígitos">
			</div>

			<div class="campo">
				<label for="nombre">Nombre: </label> <input type="text"
					name="nombre" id="nombre" value="${persona.nombre}" required
					minlength="2" maxlength="50"
					pattern="[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]{2,50}"
					title="Solo letras y espacios">
			</div>

			<div class="campo">
				<label for="apellido">Apellido: </label> <input type="text"
					name="apellido" id="apellido" value="${persona.apellido}" required
					minlength="2" maxlength="50"
					pattern="[A-Za-zÁÉÍÓÚÜÑáéíóúüñ ]{2,50}"
					title="Solo letras y espacios">
			</div>

			<div class="botones">
				<input class="boton" type="submit" value="Registrar" /> <a
					class="boton boton-secundario" href="listar">Cancelar</a>
			</div>
		</form>
	</main>
</body>
</html>