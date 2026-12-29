package br.com.BarberFlow.barbeariaFlow.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model; 
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import br.com.BarberFlow.barbeariaFlow.model.Usuario;
import br.com.BarberFlow.barbeariaFlow.repository.UsuarioRepository;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;

/**
 * Controller responsável pelo fluxo de autenticação, cadastro e acesso ao painel.
 */

@Controller
public class LoginController {

    @Autowired
    private UsuarioRepository ur;

    @PostMapping("/logar")
    public String logarUsuario(Usuario usuario, Model model, HttpServletResponse response) {
        Usuario user = ur.login(usuario.getEmail(), usuario.getSenha());
        if (user != null) {
            return "redirect:/dashboard"; // Redireciona para o painel principal após login bem-sucedido
        } 
            // Falha na autenticação
            model.addAttribute("erro", "E-mail ou senha inválidos.");
            return "login"; // Retorna à página de login com mensagem de erro
    
    }

    // Exibe a página de login
    @GetMapping("/login")
    public String mostrarLoginBarbeiro() {
        return "login";
    }

    // Exibe o formulário de cadastro
    @GetMapping("/cadastro")
    public String mostrarCadastroBarbeiro() {
        return "cadastro";
    }

    // Valida os dados recebidos e persiste o novo usuário no banco
    @PostMapping("/cadastro")
    public String cadastrarBarbeiro(@Valid Usuario usuario, BindingResult result) {
        if (result.hasErrors()) {
            return "cadastro";
        }

        ur.save(usuario);
        return "redirect:/login";
    }

    // Exibe o painel principal após a autenticação
    @GetMapping("/dashboard")
    public String mostrarHomeBarbeiro() {
        return "dashboard";
    }
}
