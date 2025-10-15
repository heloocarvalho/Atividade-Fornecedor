package com.heloisa.demo.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.heloisa.demo.entities.Fornecedor;
import com.heloisa.demo.repository.Repository;

@Service
public class FornecedorService {

     private final Repository fornecedorRepository;



@Autowired

public FornecedorService(Repository fornecedorRepository) {

    this.fornecedorRepository = fornecedorRepository; }



public Fornecedor salvarFornecedor(Fornecedor fornecedor) {

    return fornecedorRepository.save(fornecedor); }



public Fornecedor getFornecedorById(Integer id) {

    return fornecedorRepository.findById(id).orElse(null); }



public List<Fornecedor> getAllFornecer() {

    return fornecedorRepository.findAll(); }



public void deletarFornecer(Integer id) {

    fornecedorRepository.deleteById(id); }



}
