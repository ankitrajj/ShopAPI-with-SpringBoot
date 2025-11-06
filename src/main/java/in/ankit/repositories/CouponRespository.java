package in.ankit.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.Coupon;

import java.util.Optional;

public interface CouponRespository extends JpaRepository<Coupon, Long> {
    Optional<Coupon> findByCode(String couponCode);
}
