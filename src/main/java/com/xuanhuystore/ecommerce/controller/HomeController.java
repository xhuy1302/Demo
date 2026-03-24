package com.xuanhuystore.ecommerce.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;

@Controller // Đánh dấu đây là một Spring Controller
public class HomeController {

    @GetMapping("/") // Xử lý yêu cầu GET đến đường dẫn gốc "/"
    @ResponseBody // Trả về nội dung trực tiếp (không phải tên view)
    public String home() {
        return "<h1>Chào mừng đến với Cửa hàng QAOSHOPE Ecommerce!</h1>";
    }
}