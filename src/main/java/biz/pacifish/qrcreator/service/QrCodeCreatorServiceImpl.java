package biz.pacifish.qrcreator.service;

import biz.pacifish.qrcreator.models.QrInput;
import biz.pacifish.qrcreator.models.VCard;
import com.google.zxing.BarcodeFormat;
import com.google.zxing.EncodeHintType;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@Service
public class QrCodeCreatorServiceImpl implements QrCodeCreatorService {

    @Value("${qr.code.output.path}")
    String path;
    @Value("${qr.code.output.charset}")
    String charset;
    @Value("${qr.code.output.width}")
    int width;
    @Value("${qr.code.output.height}")
    int height;


    @Override
    public void generateQrCode(QrInput data) throws IOException, WriterException {
        Map<EncodeHintType, ErrorCorrectionLevel> hashMap = new HashMap<>();
        hashMap.put(EncodeHintType.ERROR_CORRECTION, ErrorCorrectionLevel.L);

        BitMatrix matrix = new MultiFormatWriter().encode(new String(data.getInput().getBytes(charset), charset),
                BarcodeFormat.QR_CODE, width, height);
        MatrixToImageWriter.writeToFile(matrix, path.substring(path.lastIndexOf('.') + 1), new File(path));
    }

    @Override
    public void generateQrCode(VCard vCard) throws IOException, WriterException {

        StringBuffer vCardString = new StringBuffer("BEGIN:VCARD\n");
        vCardString.append("VERSION:3.0\r\n")
                .append("N:" + vCard.getSurname() + ";" + vCard.getName() + ";;"+vCard.getTitle()+";\r\n")
                .append("FN:" + vCard.getTitle() + " " + vCard.getName() + " " + vCard.getSurname() + "\r\n")
                .append("URL:" + vCard.getUrl() +"\r\n")
                .append("EMAIL;type=INTERNET;type=WORK;type=pref:" + vCard.getEmail().getValue() + "\r\n" )
                .append(vCard.getContacts() + "\r\n" )
                .append("END:VCARD\r\n" );
        QrInput qrInput = new QrInput();
        qrInput.setInput(vCardString.toString());
        generateQrCode(qrInput);
    }

}
