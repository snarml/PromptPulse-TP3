package tn.isimm.promptpulse.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

/** Deux endpoints d'essai du TP : équivalent Spring de HelloServlet et lecture d'un @RequestParam. */
@RestController
public class HelloController {

    @GetMapping("/hello")
    public String hello() {
        return "Hello";
    }

    @GetMapping("/api/echo")
    public String echo(@RequestParam("message") String message) {
        return message;
    }
}
