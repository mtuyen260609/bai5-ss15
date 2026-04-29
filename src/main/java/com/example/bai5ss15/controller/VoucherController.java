package com.example.bai5ss15.controller;

import com.example.bai5ss15.service.VoucherService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequiredArgsConstructor
public class VoucherController {

    private final VoucherService voucherService;
    @PostMapping("/apply-voucher")
    public String applyVoucher(@RequestParam String code, Model model) {
        Long userId = 1L;
        try {
            String message = voucherService.applyVoucher(userId, code);
            model.addAttribute("success", message);
        } catch (Exception e) {
            model.addAttribute("error", e.getMessage());
        }
        return "cart";
    }
}