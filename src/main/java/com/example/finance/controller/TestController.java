package com.example.finance.controller;
import org.springframework.web.bind.annotation.*;
@RestController
@RequestMapping("/finance")
public class TestController {
@GetMapping("/test")
public String test(){
return "Backend working!";
}
}