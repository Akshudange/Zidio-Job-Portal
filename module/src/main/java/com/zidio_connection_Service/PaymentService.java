package com.zidio_connection_Service;

import com.zidio_connection_DTO.PaymentRequestDTO;
import com.zidio_connection_DTO.PaymentResponseDTO;
import com.zidio_connection_Entity.Payment;
import com.zidio_connection_Repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.io.FileOutputStream;
import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    @Autowired
    private PaymentRepository payRepo;

    @Autowired
    private GenerateInvoiceService invoiceService;

    public PaymentResponseDTO processPayment(PaymentRequestDTO dto) {
        Payment pay = new Payment();
        pay.setUserId(dto.getUserId());
        pay.setPlanId(dto.getPlanId());
        pay.setAmount(dto.getAmount());
        pay.setCurrency(dto.getCurrency());
        pay.setPaymentType(dto.getPaymentType());
        pay.setPaymentStatus(dto.getPaymentStatus());
        pay.setTransactionId(UUID.randomUUID().toString());
        pay.setTimeStamp(LocalDateTime.now());

        payRepo.save(pay);
        byte[] pdfBytes = invoiceService.generateInvoice(pay);
        String filePath = "Invoices/Invoice "+ pay.getTransactionId()+".pdf";
        try(FileOutputStream fos= new FileOutputStream(filePath)){

            fos.write(pdfBytes);
        }catch (Exception e){
            throw new RuntimeException("Error saving Invoice pdf", e);

        }
        RestTemplate restTemplate = new RestTemplate();
        String nofifyURL ="https://localhost:6666/api/nofify/send-invoice";

        restTemplate.postForObject(nofifyURL+"?to=user@email.com &subject= your InvoiceBody-PleaseFind attached your invoice &filePath  "+ filePath,null,String.class);

        PaymentResponseDTO response = new PaymentResponseDTO();

        response.setTransactionId(pay.getTransactionId());
        response.setPaymentStatus(pay.getPaymentStatus());
        response.setCurrency(pay.getCurrency());
        response.setAmount(pay.getAmount());

        return response;

    }
}
