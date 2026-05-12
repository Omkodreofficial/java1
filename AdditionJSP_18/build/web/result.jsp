<%@ page contentType="text/html" %>

<%

int n1 =
        Integer.parseInt(
        request.getParameter("num1"));

int n2 =
        Integer.parseInt(
        request.getParameter("num2"));

int sum = n1 + n2;

%>

<html>

<body>

<h2>

Sum = <%= sum %>

</h2>

</body>

</html>