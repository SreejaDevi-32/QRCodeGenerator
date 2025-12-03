package com.qrcode.zxing.service;


import java.io.IOException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.io.File;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.MultiFormatWriter;
import com.google.zxing.WriterException;
import com.google.zxing.client.j2se.MatrixToImageWriter;
import com.google.zxing.common.BitMatrix;

import io.micrometer.common.util.StringUtils;

@Service
public class QRCodeGeneratorService {
	
	private final Logger log = LoggerFactory.getLogger(QRCodeGeneratorService.class);
	
	@Value("${qrcode.output.directory}")
	private String outputLocation;
	
	private static final String charset = "UTF-8";
	
	private static final String strDateFormat = "yyyyMMddhhmmss";
	
	public void generateQRCode(String message) {
		
		log.info("###Generating QRCode ###");
		
		log.info("Output Directory - {}",outputLocation);
		try
		{
			String finalMessage = (StringUtils.isNotBlank(message))? message : "";
			log.info("Final Input Message - {}", finalMessage);
			processQRcode(finalMessage, prepareOutputFileName(), charset, 400, 400);
		}
	 catch (WriterException e) {
        e.printStackTrace();
    } catch (IOException e) {
        e.printStackTrace();
    }
	}
	
	
	private void processQRcode(String data, String path, String charset,int height,int width) throws WriterException, IOException
	{
		MultiFormatWriter writer = new MultiFormatWriter();
		BitMatrix matrix = writer.encode(new String(data.getBytes(charset), charset), BarcodeFormat.QR_CODE, width, height);
		MatrixToImageWriter.writeToFile(matrix, path.substring(path.lastIndexOf('.') + 1), new File(path));
	}
	
	 private String prepareOutputFileName() {
	        Date date = new Date();

	        DateFormat dateFormat = new SimpleDateFormat(strDateFormat);
	        String formattedDate= dateFormat.format(date);

	        StringBuilder sb = new StringBuilder();
	        sb.append(outputLocation).append("\\").append("QRCode-").append(formattedDate).append(".png");
	        log.info("Final output file - "+sb.toString());
	        return sb.toString();
	    }

	

}
