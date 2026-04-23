package com.desafio.cadastro.controllers;

import com.desafio.cadastro.models.User;
import com.desafio.cadastro.services.UserService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

// Camada Controller — recebe as requisições HTTP e delega ao Service

@RestController
@RequestMapping("/usuarios")
public class UserController {

    @Autowired
    private UserService userService;

    // GET /usuarios
    @GetMapping
    public ResponseEntity<List<User>> listarTodos() {
        return ResponseEntity.ok(userService.listarTodos());
    }

    // GET /usuarios/{id}
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return userService.buscarPorId(id)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensagem", "Usuário não encontrado.")));
    }

    // POST /usuarios
    @PostMapping
    public ResponseEntity<?> criar(@Valid @RequestBody User user) {
        if (userService.emailExiste(user.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("mensagem", "E-mail já cadastrado."));
        }
        User criado = userService.criar(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    // PUT /usuarios/{id}
    @PutMapping("/{id}")
    public ResponseEntity<?> atualizar(@PathVariable Long id, @RequestBody User dados) {
        return userService.atualizar(id, dados)
                .<ResponseEntity<?>>map(ResponseEntity::ok)
                .orElse(ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("mensagem", "Usuário não encontrado.")));
    }

    // DELETE /usuarios/{id}
    @DeleteMapping("/{id}")
    public ResponseEntity<?> deletar(@PathVariable Long id) {
        if (!userService.deletar(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("mensagem", "Usuário não encontrado."));
        }
        return ResponseEntity.ok(Map.of("mensagem", "Usuário removido com sucesso."));
    }
}
