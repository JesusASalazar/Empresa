<%--
    Created by IntelliJ IDEA.
    User: jesus
    Date: 8/10/25
    Time: 21:58
--%>
<%@ page language="java" contentType="text/html; charset=ISO-8859-1" pageEncoding="ISO-8859-1" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html PUBLIC "-//W3C//DTD HTML 4.01 Transitional//EN" "http://www.w3.org/TR/html4/loose.dtd">
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=ISO-8859-1">
    <!--General-->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">

    <!--Lista-->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/listar.css">
    <title>Lista de Empleados</title>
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
        <div class="list">
            <h1 class="title-list">Lista de empleados</h1>

            <table id="empleado-table" border="1">
                <tr class="table-header">
                    <th>DNI</th>
                    <th>Nombre</th>
                    <th>Sexo</th>
                    <th>Categoría</th>
                    <th>Años en la empresa</th>
                </tr>
                <c:forEach var="empleado" items="${lista}">
                    <tr class="empleado">
                        <td>
                            <!-- Enlace para editar -->
                            <a href="empleados?opcion=editar&dni=${empleado.dni}">
                                    ${empleado.dni}
                            </a>
                        </td>
                        <td>${empleado.nombre}</td>
                        <td>${empleado.sexo}</td>
                        <td>${empleado.categoria}</td>
                        <td>${empleado.anyos}</td>
                    </tr>
                </c:forEach>
            </table>

            <!-- Mensaje si no hay empleados -->
            <c:if test="${empty lista}">
                <p>No hay empleados registrados.</p>
            </c:if>
        </div>
    </div>
    <div class="footer">
        <div class="group">1ºDAW-B</div>
        <div class="developer">Jesús A. Gómez Salazar</div>
    </div>
</div>
</body>
</html>