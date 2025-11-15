package com.davidpadaria.padaria.Business;

import com.davidpadaria.padaria.infrastructure.Entitys.Usuario;
import com.davidpadaria.padaria.infrastructure.Repository.UsuarioRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class    UsuarioService {
    private final UsuarioRepository repository;
    public UsuarioService(UsuarioRepository repository) {this.repository = repository;}
    public void  salvarUsuario (Usuario usuario){repository.saveAndFlush(usuario);}


    public Usuario buscarUsuarioPorCpf (String cpf){
return repository.findByCpf(cpf)
        .orElseThrow(()-> new RuntimeException("Cpf não encontrado"));


    }

    public void deletarUsuarioPorCpf (String cpf){repository.deleteByCpf(cpf);}

    public void atualizarUsuarioPorCpf (String cpf, Usuario usuario){

        Usuario usuarioEntity = repository.findByCpf(cpf)
                .orElseThrow(()-> new RuntimeException("Usuario não encontrado"));
        if(usuario.getNome() != null){
            usuarioEntity.setNome(usuario.getNome());
        }
        if (usuario.getEmail() != null){
            usuarioEntity.setEmail(usuario.getEmail());
        }
        if (usuario.getCpf() != null) {
            usuarioEntity.setCpf(usuario.getCpf());
        }
        if (usuario.getDataNascimento() != null){
            usuarioEntity.setDataNascimento(usuario.getDataNascimento());

        }
        if (usuario.getTelefone() != null){
            usuarioEntity.setTelefone(usuario.getTelefone());
        }
        repository.save(usuarioEntity);

    }
    public List<Usuario> listarTodos(){
        return repository.findAll();
    }
}
