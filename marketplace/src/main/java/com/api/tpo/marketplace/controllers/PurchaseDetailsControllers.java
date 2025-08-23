package com.api.tpo.marketplace.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.api.tpo.marketplace.entity.PurchaseDetail;
import com.api.tpo.marketplace.service.Interfaces.PurchaseDetailsService;

import io.swagger.v3.oas.annotations.parameters.RequestBody;



@RestController
@RequestMapping("/purchase-details")
public class PurchaseDetailsControllers {

    @Autowired
    private PurchaseDetailsService purchaseDetailsService;

    @PostMapping("/create")
    public PurchaseDetail createPurchaseDetail(@RequestBody PurchaseDetail purchaseDetail) {
        return purchaseDetailsService.createPurchaseDetail(purchaseDetail);
    }

    @GetMapping("{id}")
    public PurchaseDetail getPurchaseDetail(@PathVariable Long id) {
        return purchaseDetailsService.getPurchaseDetailById(id);
    }

    @GetMapping
    public List<PurchaseDetail> getAllPurchaseDetails() {
        return purchaseDetailsService.getAllPurchaseDetails();
    }

    @PutMapping("/{id}")
    public PurchaseDetail updatePurchaseDetail(@PathVariable Long id, @RequestBody PurchaseDetail purchaseDetail) {
        return purchaseDetailsService.updatePurchaseDetail(id, purchaseDetail);
    }

    @DeleteMapping("/{id}")
    public void deletePurchaseDetail(@PathVariable Long id) {
        purchaseDetailsService.deletePurchaseDetail(id);
    }
}
