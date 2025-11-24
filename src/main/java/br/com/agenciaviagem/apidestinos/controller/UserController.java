package br.com.agenciaviagem.apidestinos.controller;

import br.com.agenciaviagem.apidestinos.model.User;
import br.com.agenciaviagem.apidestinos.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private UserRepository repository;

    @Autowired
    private PasswordEncoder encoder;

    @PostMapping("/create")
    public User create(@RequestBody User user) {
        user.setPassword(encoder.encode(user.getPassword())); // criptografa senha
        return repository.save(user);
    }
}

