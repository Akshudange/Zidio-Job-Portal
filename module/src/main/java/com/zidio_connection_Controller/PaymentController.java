package com.zidio_connection_Controller;

import com.zidio_connection_DTO.PaymentRequestDTO;
import com.zidio_connection_DTO.PaymentResponseDTO;
import com.zidio_connection_Entity.Payment;
import com.zidio_connection_Entity.SubcriptionPlan;
import com.zidio_connection_Enum.PaymentStatus;
import com.zidio_connection_Repository.PaymentRepository;
import com.zidio_connection_Repository.SubPlanRepository;
import com.zidio_connection_Service.GenerateInvoiceService;
import com.zidio_connection_Service.PaymentService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/payment")
@RequiredArgsConstructor
public class PaymentController {

    @Autowired
    private PaymentService payService;

    @Autowired
    private SubPlanRepository subPlanRepo;

    @Autowired
    private PaymentRepository payRepo;



    @PostMapping("/process")
    public ResponseEntity<PaymentResponseDTO>process(@RequestBody PaymentRequestDTO dto ){
        return ResponseEntity.ok(payService.processPayment(dto));
    }

    @GetMapping("/plans")
    public ResponseEntity<List<SubcriptionPlan>>getPlans(){
        return ResponseEntity.ok(subPlanRepo.findAll());
    }

    @PostMapping("/plans")
    public ResponseEntity<SubcriptionPlan> createPlan(@RequestBody SubcriptionPlan plan){

        return ResponseEntity.ok(subPlanRepo.save(plan));
    }
    @GetMapping("/history/{userId}")
    public ResponseEntity<List<Payment>>history(@PathVariable String userId){
        return ResponseEntity.ok(payRepo.findByUserId(userId));
    }



}
