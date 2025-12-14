package com.zjgsu.coursecloud.enrollment.api;

import org.springframework.web.bind.annotation.*;
import java.util.Map;

@RestController
@RequestMapping("/api/enrollment")
public class EnrollmentController {

    @GetMapping("/test")
    public String test() {
        return "enrollment service is running";
    }

    // ⭐ 为作业新增的 POST 接口
    @PostMapping("/create")
    public String create(@RequestBody Map<String, Object> body) {
        return "enroll success";
    }
}
