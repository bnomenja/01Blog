package blog01.controller;

import java.io.IOException;

import org.springframework.http.MediaType;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import blog01.dto.RegisterRequest;
import blog01.dto.UserDTO;
import blog01.security.UserInfo;
import blog01.service.AuthService;
import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
    private final AuthService authService;

    public  AuthController(AuthService authService){
        this.authService = authService;
    }

    @PostMapping(value = "/register", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public void register(@Valid @ModelAttribute RegisterRequest request) throws IOException{
        authService.register(request);
    }

    @GetMapping("/me")
    public UserDTO me(@AuthenticationPrincipal UserInfo info){
        System.out.println(info);
        return authService.getById(info.getId());
    }
}
