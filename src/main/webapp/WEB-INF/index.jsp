<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>

<html>
<head>
    <title>Login y Registro</title>
    <link rel="stylesheet" href="/css/styles.css">
</head>
<body>
    <form:form method="POST" action="/procesa/registro" modelAttribute="usuario">
        <h2>Registro</h2>
        <form:label path="nombreUsuario">Usuario:</form:label>
        <form:input type="text" path="nombreUsuario"/>
        <form:errors path="nombreUsuario" class="error"/><br/>

        <form:label path="password">Contraseña:</form:label>
        <form:input type="password" path="password"/>
        <form:errors path="password" class="error"/><br/>

        <form:label path="confirmacionPassword">Confirmar Contraseña:</form:label>
        <form:input type="password" path="confirmacionPassword"/>
        <form:errors path="confirmacionPassword" class="error"/><br/>

        <form:label path="correo">Correo:</form:label>
        <form:input type="text" path="correo"/>
        <form:errors path="correo" class="error"/><br/>

        <form:label path="nombre">Nombre:</form:label>
        <form:input type="text" path="nombre"/>
        <form:errors path="nombre" class="error"/><br/>

        <form:label path="apellido">Apellido:</form:label>
        <form:input type="text" path="apellido"/>
        <form:errors path="apellido" class="error"/><br/>

        <form:label path="fechaDeNacimiento">Fecha de Nacimiento:</form:label>
        <form:input path="fechaDeNacimiento" type="date"/>
        <form:errors path="fechaDeNacimiento" class="error"/><br/>

        <input type="submit" value="Registrar"/>
    </form:form>

    <form:form method="POST" action="/procesa/login" modelAttribute="loginUsuario">
        <h2>Login</h2>
        <form:label path="nombreUsuario">Usuario:</form:label>
        <form:input type="text" path="nombreUsuario"/>
        <form:errors path="nombreUsuario" class="error"/><br/>

        <form:label path="password">Contraseña:</form:label>
        <form:input type="password" path="password"/>
        <form:errors path="password" class="error"/><br/>

        <input type="submit" value="Entrar"/>
    </form:form>
</body>
</html>