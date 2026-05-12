<%@ page contentType="text/html" %>

<%

    int num =
            Integer.parseInt(
            request.getParameter("num"));

%>


<html>

<body>

<%

    if(num % 2 == 0){

%>

        <h2>

            <%= num %> is Even Number

        </h2>

<%

    }
    else{

%>

        <h2>

            <%= num %> is Odd Number

        </h2>

<%

    }

%>

</body>

</html>