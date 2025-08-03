package com.example.services;

import java.util.Optional;



import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.DTO.UserPaymentStatusDTO;
import com.example.entity.UserPaymentStatus;
import com.example.repository.UserPaymentStatusRepository;

@Service
public class UserPaymentStatusService {
	@Autowired
	
	private UserPaymentStatusRepository userPaymentStatusRepository;

	
	public UserPaymentStatus assignSubscriptionPlan(UserPaymentStatus dto) {
		UserPaymentStatus paymentStatus  = new UserPaymentStatus();
		paymentStatus.setUserId(dto.getUserId());
		paymentStatus.setPlanId(dto.getPlanId());
		paymentStatus.setSubscriptionStart(dto.getSubscriptionStart());
		paymentStatus.setSubscriptionEnd(dto.getSubscriptionEnd());
		paymentStatus.setStatus(dto.getStatus());
		
//		userPaymentStatusRepository.save(paymentStatus);
		
		UserPaymentStatus saved = userPaymentStatusRepository.save(paymentStatus);
		dto.setId(saved.getId());
		dto.setSubscriptionStart(saved.getSubscriptionStart());
		dto.setSubscriptionEnd(saved.getSubscriptionEnd());
		dto.setStatus(saved.getStatus());
		return dto;
	}
	
	public Optional<UserPaymentStatusDTO> getStatusByUserId(Long id) {
        return userPaymentStatusRepository.findByUserId(id).map(status -> {
            UserPaymentStatusDTO dto = new UserPaymentStatusDTO();
            dto.setId(status.getId());
            dto.setPlanId(status.getPlanId());
            dto.setUserId(status.getUserId());
            dto.setSubscriptionStart(status.getSubscriptionStart());
            dto.setSubscriptionEnd(status.getSubscriptionEnd());
            dto.setStatus(status.getStatus());
            return dto;
        });
    }
	
	

}






