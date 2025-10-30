<%--
  Created by IntelliJ IDEA.
  User: jesus
  Date: 24/10/25
  Time: 9:27
  To change this template use File | Settings | File Templates.
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<html>
<head>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/mostrar.css" type="image/x-icon">
    <title>Mostrar salario</title>
</head>
<body>
<div class="container">
    <div class="header">
        <a href="https://iessoterohernandez.es/">
            <img src="${pageContext.request.contextPath}/assets/img/logo-sotero.png" alt="logo-sotero" class="logo">
        </a>
        <h1>IES Sotero Hernández</h1>
    </div>

    <div class="main">
        <div class="mostrar">
            <h1 class="title-mostrar">Mostrar el salario de un empleado</h1>
        </div>
        <div class="search">
            <form action="/mostrar" method="post">
                <p>Introduce el dni</p>
                <input type="text" name="dni" pattern="^[A-Z]?[0-9]{8}[A-Z]$" required>
                <input type="submit" value="Buscar">
            </form>
        </div>
        <c:if test="${not empty empleado}">
            <fieldset class="fieldset-empleado">
                <legend>
                    <img src="${pageContext.request.contextPath}/asset/img/user.jpg" alt="empleado-default">
                </legend>

                <p><strong>${empleado.nombre}</strong></p>
                <p>Salario: ${empleado.salario}</p>
            </fieldset>
        </c:if>

    </div>

    <div class="footer">
        <div class="group">1ºDAW-B</div>
        <div class="developer">Jesús A. Gómez Salazar</div>
    </div>
</div>
</body>
</html>