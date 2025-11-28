package com.eazybank.social.oauth.example.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
public class SecureController {

    @RequestMapping("/secure")
    public String securedPage() {
        return "secure.html";
    }
}
