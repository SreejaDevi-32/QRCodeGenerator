package com.qrcode.zxing.controller;


import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.qrcode.zxing.service.QRCodeGeneratorService;

@RestController
public class QRCodeController {
	private final Logger log = LoggerFactory.getLogger(QRCodeController.class);
    @Autowired
    QRCodeGeneratorService qrCodeGeneratorService;

    @PostMapping("/qrcode")
    public String addCustomer(@RequestBody String message) {
        log.info("Input Message is {} ", message);
        qrCodeGeneratorService.generateQRCode(message);
        return "Created QR Code";
    }

}
