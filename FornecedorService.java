package com.marina.prjFornecedor.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.marina.prjFornecedor.entities.Fornecedor;
import com.marina.prjFornecedor.repositories.FornecedorRepository;


@Service
public class FornecedorService {
	 private final FornecedorRepository fornecedorRepository; 
	 
	 @Autowired
	    public FornecedorService(FornecedorRepository fornecedorRepository) {
	        this.fornecedorRepository = fornecedorRepository;
	    }
	 
	 public Fornecedor salvarFornecedor(Fornecedor fornecedor) {
	        return fornecedorRepository.save(fornecedor);
	    }

	    public Fornecedor getFornecedorById(Long id) {
	        return fornecedorRepository.findById(id).orElse(null);
	    }

	    public List<Fornecedor> getAllFornecedor() {
	        return fornecedorRepository.findAll();
	    }

	    public void deleteFornecedor(Long id) {
	    	fornecedorRepository.deleteById(id);
	    }
	    
	  //criando a função de update do Fornecedor
		public Fornecedor updateFornecedor(Long id, Fornecedor fornecedorAtualizado) {
			// procurar o Fornecedor que sera atualizado pelo id
			Optional<Fornecedor> fornecedorOptional = fornecedorRepository.findById(id);
			if(fornecedorOptional.isPresent()) {
				//atualiza
				Fornecedor fornecedor = fornecedorOptional.get();
				fornecedor.setNomeFantasia(fornecedorAtualizado.getNomeFantasia());
				fornecedor.setRazaoSocial(fornecedorAtualizado.getRazaoSocial());
				fornecedor.setCnpj(fornecedorAtualizado.getCnpj());
				fornecedor.setEndereco(fornecedorAtualizado.getEndereco());
				fornecedor.setFone(fornecedorAtualizado.getFone());
				fornecedor.setEmail(fornecedorAtualizado.getEmail());
				fornecedor.setInscricaoEstadual(fornecedorAtualizado.getInscricaoEstadual());			
				return fornecedorRepository.save(fornecedor);
			}else {
				return null;
			}
		}
}
