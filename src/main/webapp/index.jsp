<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>CD List</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #008080; } 
        table { border-collapse: collapse; width: 600px; border: 1px solid black; }
        th, td { padding: 8px; border: 1px solid black; }
        th { text-align: left; }
        .right { text-align: right; }
        input[type="submit"] { margin-left: 5px; }
    </style>
</head>
<body>

    <h1>CD list</h1>

    <table>
        <tr>
            <th>Description</th>
            <th class="right">Price</th>
            <th>&nbsp;</th>
        </tr>
        
        <c:forEach var="p" items="${products}">
            <tr>
                <td>${p.description}</td>
                <td class="right">${p.priceCurrencyFormat}</td>
                <td>
                    <form action="cart" method="post">
                        <input type="hidden" name="action" value="cart">
                        <input type="hidden" name="productCode" value="${p.code}">
                        <input type="hidden" name="quantity" value="1">
                        <input type="submit" value="Add To Cart">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

</body>
</html>