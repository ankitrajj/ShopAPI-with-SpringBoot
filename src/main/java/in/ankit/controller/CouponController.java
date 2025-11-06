package in.ankit.controller;


import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import in.ankit.responses.ApiResponse;
import in.ankit.responses.CouponCalculationResponse;
import in.ankit.services.CouponService;

@RestController
@RequestMapping("/coupons")
@RequiredArgsConstructor
public class CouponController {

    private final CouponService couponService;

 
    @GetMapping("/calculate")
    public ResponseEntity<ApiResponse<CouponCalculationResponse>> calculateCouponValue(
            @RequestParam("coupon_code") String couponCode,
            @RequestParam("total_amount") double totalAmount) {
        try {
            double finalAmount = couponService.calculateCouponValue(couponCode, totalAmount);
            return ResponseEntity.ok(ApiResponse.<CouponCalculationResponse>builder()
                    .success(true)
                    .payload(CouponCalculationResponse.builder()
                            .result(finalAmount)
                            .errorMessage(null)
                            .build())
                    .build());
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(
                    ApiResponse.<CouponCalculationResponse>builder()
                            .error(e.getMessage())
                            .payload(CouponCalculationResponse.builder()
                                    .result(totalAmount)
                                    .errorMessage(e.getMessage())
                                    .build())
                            .build()
            );
        }
    }

}
