<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
	<h1>Gestión de Usuarios - Registrar</h1>
	
	<form method="POST" action="CrearPersona">		
		<label for="cedula">Cédula: </label>
		<input type="text" name="cedula" id="cedula" value="${persona.cedula}"><br><br>
		
		<label for="nombre">Nombre: </label>
		<input type="text" name="nombre" id="nombre" value="${persona.nombre}"><br><br>
		
		<label for="apellido">Apellido: </label>
		<input type="text"  name="apellido" id="apellido" value="${persona.apellido}"><br><br>
		
		<input type="submit" value="Registrar"/>
 	</form>
</body>
</html>