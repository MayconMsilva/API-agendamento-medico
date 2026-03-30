package com.project.agendamento_medico.controller;


import com.project.agendamento_medico.entity.Usuario;
import com.project.agendamento_medico.repository.UsuarioRepository;
import com.project.agendamento_medico.service.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
@RequiredArgsConstructor
public class AuthController {


    private final UsuarioRepository repository;
    private final PasswordEncoder encoder;
    private final JwtService jwtService;

    @PostMapping("/register")
    public Usuario register(@RequestBody Usuario usuario){
        usuario.setPassword(encoder.encode(usuario.getPassword()));
        return repository.save(usuario);
    }

    @PostMapping("/login")
    public String login(@RequestBody Usuario usuario){
        Usuario user = repository.findByUsername(usuario.getUsername())
                .orElseThrow();


        if (!encoder.matches(usuario.getPassword(), user.getPassword())){
            throw new RuntimeException(("Senha Inválida"));
        }

        return jwtService.gerarToken(user.getUsername());
    }

}
