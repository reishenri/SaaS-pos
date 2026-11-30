package com.Saas.payload.dto;

import com.Saas.domain.PaymentType;
import com.Saas.modal.Branch;
import com.Saas.modal.Customer;
import com.Saas.modal.OrderItem;
import com.Saas.modal.User;
import com.razorpay.Payment;
import jakarta.persistence.ManyToOne;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.List;

@Data
@Builder
public class OrderDTO {

    private Long id;

    private Double totalAmount;

    private LocalDateTime createdAt;

    private Long branchId;
    private Long customerId;

    private BranchDTO branch;

    private UserDto cashier;

    private Customer customer;

    private PaymentType paymentType;

    private List<OrderItemDTO> items;

}
