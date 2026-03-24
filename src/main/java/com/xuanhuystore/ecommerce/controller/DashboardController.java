// Ví dụ: DashboardController.java

package com.xuanhuystore.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping("/admin") // Đặt tiền tố cho các đường dẫn admin
public class DashboardController {

    @GetMapping("/dashboard")
    public String showDashboard() {
        // Tên file template trong src/main/resources/templates/admin/
        // Giả sử file HTML của bạn có tên là dashboard.html 
        // hoặc bạn đang dùng một file HTML nào đó cho Dashboard.

        // Nếu file của bạn là 'dashboard.html' và nằm trong /templates/admin/
        // thì đường dẫn trả về là "admin/dashboard"

        return "admin/dashboard";
    }
    @GetMapping("/chat")
    public String showChatApplication() {
        // Có thể thêm dữ liệu động vào Model tại đây nếu cần thiết
        // model.addAttribute("username", "John Doe");

        // Trả về tên file template.
        // Spring Boot sẽ tìm kiếm trong src/main/resources/templates/admin/application-chat.html
        return "admin/application-chat";
    }
}