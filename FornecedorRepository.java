package com.marina.prjFornecedor.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.marina.prjFornecedor.entities.Fornecedor;



	public interface FornecedorRepository extends JpaRepository<Fornecedor, Long> {
		
	}


