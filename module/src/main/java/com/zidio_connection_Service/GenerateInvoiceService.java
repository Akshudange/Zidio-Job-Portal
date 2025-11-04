package com.zidio_connection_Service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfWriter;
import com.zidio_connection_Entity.Payment;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;

@Service
@RequiredArgsConstructor
public class GenerateInvoiceService {

    public byte[] generateInvoice(Payment payment) {

        try {
            Document doc = new Document();
            ByteArrayOutputStream baos = new ByteArrayOutputStream();

            PdfWriter.getInstance(doc, baos);
            doc.open();



            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD,16);
            Paragraph title = new Paragraph("Payment Invoice Copy",titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            doc.add(title);


            doc.add(new Paragraph(" "));
            doc.add(new Paragraph("Invoice Id:" + payment.getTransactionId()));
            doc.add(new Paragraph("User Id:" + payment.getUserId() ));
            doc.add(new Paragraph("Subscription Plan Id:" + payment.getPlanId()));
            doc.add(new Paragraph("Currency:" + payment.getCurrency()));
            doc.add(new Paragraph("Amount paid:" + payment.getAmount()));
            doc.add(new Paragraph("Payment Status:" + payment.getPaymentStatus()));
            doc.add(new Paragraph("Date:"+ payment.getTimeStamp()));


            doc.add(new Paragraph(" "));
            doc.add(new Paragraph("Thank You for Using ZIDIO"));


            doc.close();

            return baos.toByteArray();

        } catch (Exception e) {
            throw new RuntimeException("Error Generating Invoice Copy", e);
        }

    }

}
