package com.example.bai5ss15.service;

import com.example.bai5ss15.model.UserVoucher;
import com.example.bai5ss15.model.Voucher;
import com.example.bai5ss15.repository.UserVoucherRepository;
import com.example.bai5ss15.repository.VoucherRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class VoucherService {

    private final VoucherRepository voucherRepository;
    private final UserVoucherRepository userVoucherRepository;

    @Transactional
    public String applyVoucher(Long userId, String code) {
        Voucher voucher = voucherRepository.findByCode(code)
                .orElseThrow(() -> new RuntimeException("Voucher không tồn tại"));


        if (!voucher.getStatus().equals("ACTIVE")) {
            throw new RuntimeException("Voucher đã bị vô hiệu hóa");
        }

        if (voucher.getExpiryDate().isBefore(LocalDateTime.now())) {
            throw new RuntimeException("Voucher đã hết hạn");
        }

        if (voucher.getQuantity() <= 0) {
            throw new RuntimeException("Voucher đã hết lượt sử dụng");
        }

        if (userVoucherRepository.existsByUserIdAndVoucherId(userId, voucher.getId())) {
            throw new RuntimeException("Bạn đã sử dụng voucher này rồi");
        }

        voucher.setQuantity(voucher.getQuantity() - 1);
        userVoucherRepository.save(new UserVoucher(userId, voucher.getId()));
        return "Áp dụng voucher thành công!";
    }
}
