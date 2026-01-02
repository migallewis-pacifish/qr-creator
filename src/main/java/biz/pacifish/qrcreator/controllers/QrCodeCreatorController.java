package biz.pacifish.qrcreator.controllers;

import biz.pacifish.qrcreator.models.QrInput;
import biz.pacifish.qrcreator.models.VCard;
import biz.pacifish.qrcreator.service.QrCodeCreatorService;
import com.google.zxing.WriterException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;

@RestController
@RequestMapping(value = "/qrCode")
public class QrCodeCreatorController {
    private QrCodeCreatorService qrCodeCreatorService;

    @PostMapping("/create")
    public void createQRCode(@RequestBody QrInput qrInput) throws IOException, WriterException {
        this.qrCodeCreatorService.generateQrCode(qrInput);
    }

    @PostMapping("/create/vcard")
    public void createVCard(@RequestBody VCard vCard) throws IOException, WriterException {
        this.qrCodeCreatorService.generateQrCode(vCard);
    }

    @Autowired
    public void setQrCodeCreatorService(QrCodeCreatorService qrCodeCreatorService) {
        this.qrCodeCreatorService = qrCodeCreatorService;
    }
}
