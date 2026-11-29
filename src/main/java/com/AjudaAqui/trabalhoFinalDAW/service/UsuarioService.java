package com.AjudaAqui.trabalhoFinalDAW.service;

import com.AjudaAqui.trabalhoFinalDAW.model.Papel;
import com.AjudaAqui.trabalhoFinalDAW.model.Usuario;
import com.AjudaAqui.trabalhoFinalDAW.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario buscarPorId(Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado."));
    }

    @Transactional
    public void salvar(Usuario usuario) {
        if (usuario.getId() == null) {
            if (usuarioRepository.existsByLogin(usuario.getLogin())) {
                throw new IllegalArgumentException("Já existe um usuário com este login.");
            }
            if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
                throw new IllegalArgumentException("A senha é obrigatória para novos usuários.");
            }
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        } else {
            if (usuarioRepository.existsByLoginAndIdNot(usuario.getLogin(), usuario.getId())) {
                throw new IllegalArgumentException("Já existe outro usuário com este login.");
            }
            Usuario existente = buscarPorId(usuario.getId());

            boolean eraAdminAtivo = existente.getPapel() == Papel.ADMIN && existente.isAtivo();
            boolean continuaraAdminAtivo = usuario.getPapel() == Papel.ADMIN && usuario.isAtivo();

            if (eraAdminAtivo && !continuaraAdminAtivo) {
                long outrosAdminsAtivos = usuarioRepository.countByPapelAndAtivoTrueAndIdNot(Papel.ADMIN, usuario.getId());
                if (outrosAdminsAtivos == 0) {
                    throw new IllegalArgumentException("Operação bloqueada: o sistema precisa ter pelo menos 1 administrador ativo.");
                }
            }

            if (usuario.getSenha() == null || usuario.getSenha().isBlank()) {
                usuario.setSenha(existente.getSenha());
            } else {
                usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            }
        }
        usuarioRepository.save(usuario);
    }

    @Transactional
    public void excluir(Long id, String loginLogado) {
        Usuario usuario = buscarPorId(id);
        if (usuario.getLogin().equals(loginLogado)) {
            throw new IllegalArgumentException("Você não pode excluir o próprio usuário logado.");
        }
        if (usuario.getPapel() == Papel.ADMIN && usuario.isAtivo()) {
            long outrosAdminsAtivos = usuarioRepository.countByPapelAndAtivoTrueAndIdNot(Papel.ADMIN, id);
            if (outrosAdminsAtivos == 0) {
                throw new IllegalArgumentException("Operação bloqueada: não é possível excluir o único administrador ativo.");
            }
        }
        usuarioRepository.delete(usuario);
    }
}