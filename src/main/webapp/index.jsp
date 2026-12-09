<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
    <head>
        <meta charset="utf-8">
        <title>Gateway application</title>
        <link rel="stylesheet" href="styles/main.css" type="text/css"/>
    </head>
    <body>
        <c:if test="${sqlStatement == null}">
            <c:set var="sqlStatement" value="SELECT * FROM Users" />
        </c:if>

        <h1>The SQL Gateway</h1>
        <p>Enter an SQL statement and click the Execute button.</p>
        <h2>SQL statement:</h2>
        <form action="sqlGateway" method="post">
           <textarea name="sqlStatement" cols="60" rows="8">${sqlStatement}</textarea><br>
           <input type="submit" value="Execute">
        </form>

        <h2>SQL result:</h2>
        ${sqlResult}
    </body>
</html>
