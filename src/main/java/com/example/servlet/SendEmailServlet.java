package com.example.servlet;

import com.example.util.MailUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.logging.Logger;

@WebServlet("/sendEmail")
public class SendEmailServlet extends HttpServlet {
    private static final Logger LOGGER = Logger.getLogger(SendEmailServlet.class.getName());

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("message", "Phương thức GET không được hỗ trợ. Vui lòng sử dụng form để gửi email.");
        request.setAttribute("messageType", "error");
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        // Đảm bảo mã hóa UTF-8
        request.setCharacterEncoding("UTF-8");

        // Lấy dữ liệu từ form
        String toEmail = request.getParameter("toEmail");
        String subject = request.getParameter("subject");
        String messageBody = request.getParameter("messageBody");

        // Log dữ liệu nhận được
        LOGGER.info("Received form data: toEmail=" + toEmail + ", subject=" + subject + ", messageBody=" + messageBody);

        // Kiểm tra dữ liệu đầu vào
        if (toEmail == null || toEmail.trim().isEmpty()) {
            LOGGER.warning("toEmail is null or empty");
            request.setAttribute("message", "Email người nhận không được để trống.");
            request.setAttribute("messageType", "error");
        } else if (subject == null || subject.trim().isEmpty()) {
            LOGGER.warning("subject is null or empty");
            request.setAttribute("message", "Tiêu đề email không được để trống.");
            request.setAttribute("messageType", "error");
        } else if (messageBody == null || messageBody.trim().isEmpty()) {
            LOGGER.warning("messageBody is null or empty");
            request.setAttribute("message", "Nội dung email không được để trống.");
            request.setAttribute("messageType", "error");
        } else if (!toEmail.matches("^[A-Za-z0-9+_.-]+@(.+)$")) {
            LOGGER.warning("Invalid email format: " + toEmail);
            request.setAttribute("message", "Email không hợp lệ.");
            request.setAttribute("messageType", "error");
        } else {
            try {
                // Tạo nội dung email
                String from = "your-email@gmail.com"; // Thay bằng email Gmail của bạn
                String body = messageBody + "\n\nTrân trọng,\nĐội ngũ Email App";

                // Gửi email
                LOGGER.info("Attempting to send email to: " + toEmail);
                MailUtil.sendMail(toEmail, from, subject, body, false);

                request.setAttribute("message", "Email đã được gửi thành công!");
                request.setAttribute("messageType", "success");
                LOGGER.info("Email sent successfully to: " + toEmail);
            } catch (Exception e) {
                LOGGER.severe("Failed to send email: " + e.getMessage());
                request.setAttribute("message", "Không thể gửi email: " + e.getMessage());
                request.setAttribute("messageType", "error");
            }
        }

        // Chuyển tiếp về index.jsp
        request.getRequestDispatcher("/index.jsp").forward(request, response);
    }
}