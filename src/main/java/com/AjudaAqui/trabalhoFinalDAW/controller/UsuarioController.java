package com.AjudaAqui.trabalhoFinalDAW.controller;

import com.AjudaAqui.trabalhoFinalDAW.model.Papel;
import com.AjudaAqui.trabalhoFinalDAW.model.Usuario;
import com.AjudaAqui.trabalhoFinalDAW.service.UsuarioService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/usuarios")
@RequiredArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping
    public String index(Model model) {
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "usuarios/index";
    }

    @GetMapping("/novo")
    public String novo(Model model) {
        model.addAttribute("usuario", new Usuario());
        model.addAttribute("papeis", Papel.values());
        return "usuarios/form";
    }

    @GetMapping("/editar/{id}")
    public String editar(@PathVariable Long id, Model model) {
        Usuario usuario = usuarioService.buscarPorId(id);
        usuario.setSenha(""); // Não exibe o hash na edição
        model.addAttribute("usuario", usuario);
        model.addAttribute("papeis", Papel.values());
        return "usuarios/form";
    }

    @PostMapping("/salvar")
    public String salvar(@Valid @ModelAttribute("usuario") Usuario usuario,
                         BindingResult result,
                         Model model,
                         RedirectAttributes redirectAttributes) {
        if (result.hasErrors()) {
            model.addAttribute("papeis", Papel.values());
            return "usuarios/form";
        }
        try {
            usuarioService.salvar(usuario);
            redirectAttributes.addFlashAttribute("mensagemSucesso", "Usuário salvo com sucesso!");
            return "redirect:/usuarios";
        } catch (IllegalArgumentException e) {
            model.addAttribute("erroNegocio", e.getMessage());
            model.addAttribute("papeis", Papel.values());
            return "usuarios/form";
        }
    }

    @DeleteMapping("/excluir/{id}")
    public String excluir(@PathVariable Long id, Authentication auth, Model model) {
        try {
            usuarioService.excluir(id, auth.getName());
        } catch (IllegalArgumentException e) {
            model.addAttribute("erroTabela", e.getMessage());
        }
        model.addAttribute("usuarios", usuarioService.listarTodos());
        return "usuarios/tabela :: tabela";
    }
}