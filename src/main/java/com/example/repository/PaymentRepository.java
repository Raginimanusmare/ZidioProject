package com.example.repository;





	import java.util.List;
	import java.util.Optional;

	import org.springframework.data.jpa.repository.JpaRepository;
	import org.springframework.stereotype.Repository;

	import com.example.entity.Payment;
	import com.example.Enum.PaymentStatus;

	@Repository
	public interface PaymentRepository extends JpaRepository<Payment, Long> {

	    
	    List<Payment> findByUserId(Long userId);

	    
	    List<Payment> findByPlanId(Long planId);

	    
	    Optional<Payment> findByTransactionId(String transactionId);

	    
	    List<Payment> findByPaymentStatus(PaymentStatus status);
	}


