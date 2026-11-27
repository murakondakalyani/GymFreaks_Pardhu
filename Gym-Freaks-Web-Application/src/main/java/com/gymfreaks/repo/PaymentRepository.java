package com.gymfreaks.repo;
import com.gymfreaks.model.Payment; import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface PaymentRepository extends JpaRepository<Payment,Long> { List<Payment> findByMemberIdOrderByPaidAtDesc(Long memberId); }
