package com.phsshenrique.qrcode.generator.controller;


import com.phsshenrique.qrcode.generator.domain.QrCodeRequestDTO;
import com.phsshenrique.qrcode.generator.domain.QrCodeResponseDTO;
import com.phsshenrique.qrcode.generator.service.QrCodeService;
import org.apache.tomcat.util.http.fileupload.FileUpload;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/qrcode")
public class QrCodeController {


    private final QrCodeService qrCodeService;

    public QrCodeController(QrCodeService qrCodeService) {
        this.qrCodeService = qrCodeService;
    }
    @PostMapping
    public ResponseEntity<QrCodeResponseDTO> create(@RequestBody QrCodeRequestDTO request){

        try {
            QrCodeResponseDTO response = this.qrCodeService.createQrCode(request.text());
            return ResponseEntity.ok(response);
        }  catch (Exception e) {
            System.out.println(e);
            return ResponseEntity.internalServerError().build();
        }

    }
}
