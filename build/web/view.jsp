<%-- 
    Document   : View
    Created on : 16 Feb 2026, 20:36:47
    Author     : skosa
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Encryption Page</title>
    </head>
    <body>
        <%
            String text=(String)request.getAttribute("plainMesg");
            String encryption=(String) request.getAttribute("encrypted");
            
            %>
            <p>
                Plain text -><b><%=text%></b>
                <br><!-- comment -->
                Encrypted text -><b><%=encryption%></b>
                
                <br><!-- comment -->
                 Click on here to <a href="index.html">go back to start page</a>
                <br><!-- comment -->
                Click on here to <a href="encryption.html">enter another message</a>
            </p>
    </body>
</html>
