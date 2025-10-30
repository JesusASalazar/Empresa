<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <!--General-->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/style.css">

    <!--Menu-->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/assets/css/menu.css">
    <title>Menu</title>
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
            <div class="menu">
                <h1 class="title-menu">MENÚ DE EMPRESA</h1>

                <div class="options">

                    <div class="option">
                        <a href="${pageContext.request.contextPath}/menu?opcion=listar">
                            Empleados
                        </a>
                    </div>

                    <div class="option">
                        <a href="${pageContext.request.contextPath}/menu?opcion=mostrar">
                            Salario
                        </a>
                    </div>

                    <div class="option">
                        <a href="${pageContext.request.contextPath}/menu?opcion=modificar">
                            Modificar
                        </a>
                    </div>

                </div>

            </div>
        </div>

        <div class="footer">
            <div class="group">1ºDAW-B</div>
            <div class="developer">Jesús A. Gómez Salazar</div>
        </div>

    </div>
</body>

</html>