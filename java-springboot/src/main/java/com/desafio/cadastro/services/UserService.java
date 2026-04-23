package com.desafio.cadastro.services;

import com.desafio.cadastro.models.User;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.atomic.AtomicLong;

// Camada Service — contém a lógica de negócio e intermedia Controller e Model

@Service
public class UserService {

    private final List<User> usuarios = new ArrayList<>();
    private final AtomicLong contador = new AtomicLong(1);

    public List<User> listarTodos() {
        return usuarios;
    }

    public Optional<User> buscarPorId(Long id) {
        return usuarios.stream().filter(u -> u.getId().equals(id)).findFirst();
    }

    public boolean emailExiste(String email) {
        return usuarios.stream().anyMatch(u -> u.getEmail().equals(email));
    }

    public User criar(User user) {
        user.setId(contador.getAndIncrement());
        user.setCriadoEm(LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME));
        usuarios.add(user);
        return user;
    }

    public Optional<User> atualizar(Long id, User dados) {
        return buscarPorId(id).map(u -> {
            if (dados.getNome() != null) u.setNome(dados.getNome());
            if (dados.getEmail() != null) u.setEmail(dados.getEmail());
            if (dados.getSenha() != null) u.setSenha(dados.getSenha());
            return u;
        });
    }

    public boolean deletar(Long id) {
        return usuarios.removeIf(u -> u.getId().equals(id));
    }
}
