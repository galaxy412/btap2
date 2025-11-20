<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Your Cart</title>
    <style>
        body { font-family: Arial, sans-serif; margin: 20px; }
        h1 { color: #008080; }
        table { border-collapse: collapse; border: 1px solid black; min-width: 600px;}
        th, td { padding: 5px 10px; border: 1px solid black; }
        th { text-align: left; background-color: white; }
        .right { text-align: right; }
        .action-btn { margin-left: 5px; }
    </style>
</head>
<body>

    <h1>Your cart</h1>

    <table>
        <tr>
            <th>Quantity</th>
            <th>Description</th>
            <th class="right">Price</th>
            <th class="right">Amount</th>
            <th>&nbsp;</th>
        </tr>
        
        <c:forEach var="item" items="${cart.items}">
            <tr>
                <td>
                    <form action="cart" method="post" style="display:inline;">
                        <input type="hidden" name="action" value="cart">
                        <input type="hidden" name="productCode" value="${item.product.code}">
                        <input type="text" name="quantity" value="${item.quantity}" style="width: 30px;">
                        <input type="submit" value="Update" class="action-btn">
                    </form>
                </td>
                <td>${item.product.description}</td>
                <td class="right">${item.product.priceCurrencyFormat}</td>
                <td class="right">${item.totalCurrencyFormat}</td>
                <td>
                    <form action="cart" method="post">
                        <input type="hidden" name="action" value="cart">
                        <input type="hidden" name="productCode" value="${item.product.code}">
                        <input type="hidden" name="quantity" value="0">
                        <input type="submit" value="Remove Item">
                    </form>
                </td>
            </tr>
        </c:forEach>
    </table>

    <br>
    <form action="cart" method="post">
        <input type="hidden" name="action" value="shop">
        <input type="submit" value="Continue Shopping">
    </form>

</body>
</html>