<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Survey Result</title>
        <style>
            /* CSS để giống ảnh mẫu */
            body {
                font-family: Arial, Helvetica, sans-serif;
                margin: 20px;
                background-color: white;
            }
            h1 {
                color: #006666; /* Màu xanh cổ vịt đậm */
                font-size: 24px;
                margin-bottom: 10px;
            }
            p {
                font-size: 14px;
                color: #333;
                margin-bottom: 15px;
            }
            table {
                border-collapse: collapse;
            }
            td {
                padding: 4px 0;
                font-size: 14px;
                vertical-align: top;
            }
            .label {
                font-weight: bold;
                width: 110px; /* Độ rộng cột nhãn */
                color: #000;
            }
            .value {
                color: #333;
            }
        </style>
    </head>
    <body>
        <h1>Thanks for taking our survey!</h1>
        
        <p>Here is the information that you entered:</p>
        
        <table>
            <tr>
                <td class="label">Email:</td>
                <td class="value">${user.email}</td>
            </tr>
            <tr>
                <td class="label">First Name:</td>
                <td class="value">${user.firstName}</td>
            </tr>
            <tr>
                <td class="label">Last Name:</td>
                <td class="value">${user.lastName}</td>
            </tr>
            <tr>
                <td class="label">Heard From:</td>
                <td class="value">${user.heardFrom}</td>
            </tr>
            <tr>
                <td class="label">Updates:</td>
                <td class="value">${user.updates}</td>
            </tr>
            <tr>
                <td class="label">Contact Via:</td>
                <td class="value">${user.contactVia}</td>
            </tr>
        </table>
    </body>
</html>