package in.ankit.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import in.ankit.models.CouponCondition;

import java.util.List;

public interface CouponConditionRepository extends JpaRepository<CouponCondition, Long> {
    List<CouponCondition> findByCouponId(Long couponId);
}
