package com.sara.hospital_api.service;

import com.sara.hospital_api.repository.MedicoRepository;
import org.springframework.stereotype.Service;
import com.sara.hospital_api.entity.Medico;

import java.util.List;
import java.util.Optional;

@Service
public class MedicoService {

    private final MedicoRepository repository;

    public MedicoService(MedicoRepository repository) {
        this.repository = repository;
    }

    public Medico salvar(Medico medico) {
        return repository.save(medico);
    }

    public List<Medico> listarTodos() {
        return repository.findAll();
    }

    public Optional<Medico> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public void deletar(Long id) {
        repository.deleteById(id);
    }

    public Medico atualizar(Long id, Medico medicoAtualizado) {
        return repository.findById(id)
                .map(medico -> {
                    medico.setNome(medicoAtualizado.getNome());
                    medico.setCrm(medicoAtualizado.getCrm());
                    medico.setEspecialidade(medicoAtualizado.getEspecialidade());
                    return repository.save(medico);
                })
                .orElseThrow(() -> new RuntimeException("Médico não encontrado"));
    }
}
