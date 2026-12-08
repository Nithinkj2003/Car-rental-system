package com.carrental.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.carrental.entity.Variant;
import com.carrental.service.VariantService;

@RestController
@RequestMapping("/variants")
public class VariantController {

    @Autowired
    private VariantService variantService;

    @PostMapping
    public Variant saveVariant(@RequestBody Variant variant) {
        return variantService.saveVariant(variant);
    }

//    @GetMapping
//    public List<Variant> getAllVariants() {
//        return variantService.getAllVariants();
//    }
    
    
    @GetMapping
    public List<Variant> getAllVariants() {

        System.out.println("========== GET VARIANTS ==========");

        return variantService.getAllVariants();
    }
}