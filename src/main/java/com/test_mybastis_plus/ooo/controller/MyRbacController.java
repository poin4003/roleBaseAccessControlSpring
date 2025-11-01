package com.test_mybastis_plus.ooo.controller;

import org.springframework.web.bind.annotation.RestController;

import com.test_mybastis_plus.ooo.entity.ShopeeUser;

import lombok.RequiredArgsConstructor;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.Authentication;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@EnableWebSecurity
@EnableMethodSecurity
@RequiredArgsConstructor
public class MyRbacController {

    @GetMapping("/user/info")
    public ResponseEntity<ShopeeUser> index(Authentication authentication) {
        System.out.println(authentication);
        ShopeeUser principal = (ShopeeUser)authentication.getPrincipal();
        return ResponseEntity.ok(principal);
    }

    @GetMapping("/admin/manager/user")
    public ResponseEntity<String> managerShop() {
        return ResponseEntity.ok("Admin page: Manager Shop...");
    }
    
    @PreAuthorize("hasRole('ADMIN')")
    @GetMapping("/admin/manager/statistics")
    public ResponseEntity<String> statistic() {
        return ResponseEntity.ok("Delete User Page: Delete is ok...");
    }
    
    @PreAuthorize("hasAuthority('seller:product:manage')")
    @GetMapping("/shop/manager/product")
    public ResponseEntity<String> managerProduct() {
        return ResponseEntity.ok("Shop Page: Manager product...");
    }

    @PreAuthorize("hasAuthority('seller:order:manage')")
    @GetMapping("/shop/manager/order")
    public ResponseEntity<String> managerOrder() {
        return ResponseEntity.ok("Shop Page: Manager order...");
    }
    
}
