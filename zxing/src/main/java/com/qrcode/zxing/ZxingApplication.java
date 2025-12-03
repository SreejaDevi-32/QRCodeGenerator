package com.qrcode.zxing;

import java.util.Scanner;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import io.micrometer.common.util.StringUtils;

@SpringBootApplication
public class ZxingApplication implements CommandLineRunner{

	public static void main(String[] args) {
		SpringApplication.run(ZxingApplication.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
		while(true)
		{
			Scanner sc = new Scanner(System.in);
			String inputMessage = sc.nextLine();
			
			if(StringUtils.isNotBlank(inputMessage))
			{
				
			}
		}
	}

}
