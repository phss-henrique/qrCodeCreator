package com.phsshenrique.qrcode.generator.service;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.QRCodeWriter;
import com.phsshenrique.qrcode.generator.domain.QrCodeResponseDTO;
import com.phsshenrique.qrcode.generator.ports.StoragePort;
import org.springframework.stereotype.Service;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.UUID;

@Service
public class QrCodeService {


    private final StoragePort storagePort;

    public QrCodeService(StoragePort storagePort) {
        this.storagePort = storagePort;
    }
    public QrCodeResponseDTO createQrCode(String text) throws WriterException, IOException {
        QRCodeWriter qrCodeWriter = new QRCodeWriter();
        BitMatrix bitMatrix = qrCodeWriter.encode(text, BarcodeFormat.QR_CODE, 200, 200 );

        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        MatrixToImageWriter.writeToStream(bitMatrix, "png", byteArrayOutputStream);
        byte[] fileData = byteArrayOutputStream.toByteArray();

        String url = storagePort.uploadFile(fileData, UUID.randomUUID().toString(), "image/png");

        return new QrCodeResponseDTO(url);
    }
}
