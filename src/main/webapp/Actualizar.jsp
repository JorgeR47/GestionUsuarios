<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Actualizar</title>
</head>
<body>

<h1> Gestion usuarios - actualizar
</h1>
<form method="POST" action="/ActualizarPersona">
<label for="id"> Id</label>
<input type="text" id="id" name="id" value="${persona.id}" readonly> </input>


<label for="cedula"> cedula</label>
<input type="text" id="id" name="cedula" value="${persona.cedula}" > </input>


<label for="nombre"> nombre</label>
<input type="text" id="id" name="nombre" value="${persona.nombre}" > </input>


<label for="apellido"> apellido</label>
<input type="text" id="id" name="apellido" value="${persona.apellido}" > </input>

<label for="id"> Id</label>
<label for="id"> Id</label>
</form>

</body>
</html>