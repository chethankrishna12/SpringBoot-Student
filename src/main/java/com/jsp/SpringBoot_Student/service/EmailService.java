package com.jsp.SpringBoot_Student.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import com.jsp.SpringBoot_Student.util.OtpUtil;

@Service
public class EmailService {

	@Autowired
	JavaMailSender sender;

	@Autowired
	OtpUtil otputil;

//	public String sendmail(String toEmail, String otp) {
//		SimpleMailMessage message = new SimpleMailMessage();
//		message.setFrom("chethankrishna9999@gmail.com");
//		message.setTo(toEmail);
//		message.setSubject("request for otp verification");
//		message.setText("otp shared for verification" + ":" + otp);
//		sender.send(message);
//
//		return "Email Sent Successfully";
//
//	}
	
	public String sendmail(String toEmail, String otp) {

	    try {
	        System.out.println("Email sending started...");
	        System.out.println("Receiver: " + toEmail);

	        SimpleMailMessage message = new SimpleMailMessage();

	        message.setFrom("your-email@gmail.com");
	        message.setTo(toEmail);
	        message.setSubject("OTP Verification");
	        message.setText("Your OTP is: " + otp);

	        sender.send(message);

	        System.out.println("Email sent successfully!");

	        return "Email Sent Successfully";

	    } catch (Exception e) {
	        e.printStackTrace();
	        return "Email sending failed";
	    }
	}

}
