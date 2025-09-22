package com.example.demo.Service;

import com.example.demo.DTO.ClienteDTO;
import com.example.demo.Entity.Cliente;
import com.example.demo.Repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Date;
import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository ClienteRepository;

    public List<ClienteDTO> findAllClientes(){
        return ClienteRepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }
    public Optional<ClienteDTO> findClienteById(Long id){
        return ClienteRepository.findById(id)
                .map(this::toDTO);
    }
    public ClienteDTO saveCliente(Cliente cliente){
        Cliente clienteSaved = ClienteRepository.save(cliente);
        return toDTO(clienteSaved);
    }
    public void deleteCliente(Long id){
        ClienteRepository.deleteById(id);
    }
    public ClienteDTO updateCliente(Long id, Cliente updateCliente){
        return ClienteRepository.findById(id)
                .map(cliente -> {
                    cliente.setNome(updateCliente.getNome());
                    cliente.setEmail(updateCliente.getEmail());
                    cliente.setDataNascimento(updateCliente.getDataNascimento());
                    cliente.setSenha(updateCliente.getSenha());

                    Cliente clienteSaved = ClienteRepository.save(cliente);
                    return toDTO(clienteSaved);
                }).orElseThrow(() -> new RuntimeException("Aluno não existe!"));
    }
    // Mapper
    private ClienteDTO toDTO(Cliente cliente){
        return new ClienteDTO(cliente.getId(), cliente.getNome(), cliente.getCpf(), cliente.getEmail(),cliente.getDataNascimento(), cliente.getEndereco(), cliente.getTelefone());
    }

}
