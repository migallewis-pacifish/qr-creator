package biz.pacifish.qrcreator.service;

import biz.pacifish.qrcreator.models.QrInput;
import biz.pacifish.qrcreator.models.VCard;
import com.google.zxing.WriterException;

import java.io.IOException;


public interface QrCodeCreatorService {
    void generateQrCode(QrInput data) throws IOException, WriterException;
    void generateQrCode(VCard vcard) throws IOException, WriterException;
}

