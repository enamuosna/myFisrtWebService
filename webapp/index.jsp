<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>My First Web Service</title>
    <style>
        body { font-family: Arial, sans-serif; max-width: 600px; margin: 50px auto; padding: 20px; }
        h1 { color: #1F4E79; }
        a { display: block; margin: 10px 0; padding: 10px; background: #2E75B6; color: white;
            text-decoration: none; border-radius: 5px; width: fit-content; }
        a:hover { background: #1F4E79; }
        .info { background: #EBF3FB; padding: 15px; border-left: 4px solid #2E75B6; margin: 20px 0; }
    </style>
</head>
<body>
    <h1>Mon Premier Web Service Java</h1>
    <div class="info">
        <strong>Service :</strong> Calculator (add, subtract)<br>
        <strong>Framework :</strong> Apache Axis 1.4<br>
        <strong>Serveur :</strong> Apache Tomcat 8.5
    </div>
    <a href="Calculator.jws">Acceder au Web Service Calculator</a>
    <a href="Calculator.jws?wsdl">Voir le WSDL (contrat du service)</a>
    <a href="hello">Tester HelloServlet</a>
</body>
</html>
