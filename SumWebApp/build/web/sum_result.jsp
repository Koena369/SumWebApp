<%-- 
    Document   : sum_result
    Created on : 12 Mar 2026, 09:17:18
    Author     : Student
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Sum Result</title>
    </head>
    <body>
        <h1>Result</h1>
        
        <p>
            The sum of the two numbers is: <b><%= request.getAttribute("sum")%></b>
        </p>
        <p>
            Click <a href="index.html">here</a> to go back to the main page.
        </p>
    
    </body>
</html>
