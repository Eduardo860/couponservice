package com.microservices.couponservice.controller;

import com.microservices.couponservice.model.Coupon;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/coupons-api")
public class CouponController {

    private Map<Long, Coupon> coupons = new HashMap<>();
    private Long idCounter = 1L;

    public CouponController() {
        // Datos de ejemplo
        coupons.put(1L, new Coupon(1L, "SAVE10", 10.0, "10% de descuento"));
        coupons.put(2L, new Coupon(2L, "SAVE20", 20.0, "20% de descuento"));
        coupons.put(3L, new Coupon(3L, "SAVE50", 50.0, "50% de descuento"));
        idCounter = 4L;
    }

    @GetMapping
    public ResponseEntity<List<Coupon>> getAllCoupons() {
        return ResponseEntity.ok(new ArrayList<>(coupons.values()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Coupon> getCouponById(@PathVariable Long id) {
        Coupon coupon = coupons.get(id);
        if (coupon != null) {
            return ResponseEntity.ok(coupon);
        }
        return ResponseEntity.notFound().build();
    }

    @GetMapping("/code/{code}")
    public ResponseEntity<Coupon> getCouponByCode(@PathVariable String code) {
        Coupon coupon = coupons.values().stream()
                .filter(c -> c.getCode().equalsIgnoreCase(code))
                .findFirst()
                .orElse(null);
        if (coupon != null) {
            return ResponseEntity.ok(coupon);
        }
        return ResponseEntity.notFound().build();
    }

    @PostMapping
    public ResponseEntity<Coupon> createCoupon(@RequestBody Coupon coupon) {
        coupon.setId(idCounter++);
        coupons.put(coupon.getId(), coupon);
        return ResponseEntity.ok(coupon);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Coupon> updateCoupon(@PathVariable Long id, @RequestBody Coupon coupon) {
        if (coupons.containsKey(id)) {
            coupon.setId(id);
            coupons.put(id, coupon);
            return ResponseEntity.ok(coupon);
        }
        return ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCoupon(@PathVariable Long id) {
        if (coupons.remove(id) != null) {
            return ResponseEntity.ok().build();
        }
        return ResponseEntity.notFound().build();
    }
}
