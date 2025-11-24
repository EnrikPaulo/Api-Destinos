package br.com.agenciaviagem.apidestinos.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RoleTestController {

    @GetMapping("/admin-only")
    public String adminOnly() {
        return "Acesso permitido: ADMIN";
    }

    @GetMapping("/user-or-admin")
    public String userOrAdmin() {
        return "Acesso permitido: USER ou ADMIN";
    }
}
