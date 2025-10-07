<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head>
    <title>Gửi Email</title>
    <link rel="stylesheet" href="styles/main.css">
    <script>
        function validateForm() {
            const toEmail = document.getElementById("toEmail").value.trim();
            const subject = document.getElementById("subject").value.trim();
            const messageBody = document.getElementById("messageBody").value.trim();
            if (!toEmail || !subject || !messageBody) {
                alert("Vui lòng điền đầy đủ tất cả các trường.");
                return false;
            }
            const emailPattern = /^[A-Za-z0-9+_.-]+@(.+)$/;
            if (!emailPattern.test(toEmail)) {
                alert("Email không hợp lệ.");
                return false;
            }
            console.log("Form data:", { toEmail, subject, messageBody }); // Debug
            return true;
        }
    </script>
</head>
<body>
<div class="container">
    <h1>Gửi Email</h1>
    <%
        String message = (String) request.getAttribute("message");
        String messageType = (String) request.getAttribute("messageType");
        if (message != null) {
    %>
    <div class="message <%= messageType %>"><%= message %></div>
    <% } %>
    <form action="sendEmail" method="post" onsubmit="return validateForm()">
        <label for="toEmail">Email người nhận:</label>
        <input type="email" id="toEmail" name="toEmail" required>
        <label for="subject">Tiêu đề email:</label>
        <input type="text" id="subject" name="subject" required>
        <label for="messageBody">Nội dung email:</label>
        <textarea id="messageBody" name="messageBody" rows="5" required></textarea>
        <input type="submit" value="Gửi Email">
    </form>
</div>
</body>
</html>