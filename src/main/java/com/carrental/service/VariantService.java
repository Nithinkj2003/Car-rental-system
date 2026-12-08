package com.carrental.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.carrental.entity.Variant;
import com.carrental.repository.VariantRepository;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class VariantService {
	
	@Autowired
    private  VariantRepository variantRepository;

    public Variant saveVariant(Variant variant) {
        return variantRepository.save(variant);
    }

    public List<Variant> getAllVariants() {
        return variantRepository.findAll();
    }
}