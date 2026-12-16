<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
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
			<h1>Gestión de Usuarios - Registrar</h1>
		</div>

		<form class="formulario" method="POST" action="CrearPersona">
			<div class="campo">
				<label for="cedula">Cédula: </label>
				<input type="text" name="cedula" id="cedula" value="${persona.cedula}">
			</div>

			<div class="campo">
				<label for="nombre">Nombre: </label>
				<input type="text" name="nombre" id="nombre" value="${persona.nombre}">
			</div>

			<div class="campo">
				<label for="apellido">Apellido: </label>
				<input type="text" name="apellido" id="apellido" value="${persona.apellido}">
			</div>

			<div class="botones">
				<input class="boton" type="submit" value="Registrar"/>
			</div>
		</form>
	</main>
</body>
</html>