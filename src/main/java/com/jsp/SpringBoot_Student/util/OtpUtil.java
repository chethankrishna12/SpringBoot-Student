package com.jsp.SpringBoot_Student.util;

import java.util.Random;

import org.springframework.stereotype.Component;

@Component
public class OtpUtil {
	
	public String generateOtp() {
		Random r=new Random();
		int otp=100000+r.nextInt(900000);
		return String.valueOf(otp);
	}

}
