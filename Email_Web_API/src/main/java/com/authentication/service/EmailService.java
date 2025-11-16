package com.authentication.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailSender;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {
	
	@Autowired
	private JavaMailSender mailsender;
	
	public void sendEmail(String subject,String message,String to) {
		
		SimpleMailMessage m=new SimpleMailMessage();
		m.setFrom("flightbookkaro@gmail.com");
		m.setTo(to);
		m.setText(message);
		m.setSubject(subject);
		
		mailsender.send(m);
		System.out.println();
	
	}

}

/*
 * String from="flightbookkaro@gmail.com";
		
		String host="smtp.gmail.com";
		
		Properties properties= System.getProperties();
		System.out.println("PROPERTIES"+properties);
		
		properties.put("mail.smtp.host", host);
		properties.put("mail.smtp.port", "465");
		properties.put("mail.smtp.ssl.enable", "true");
		properties.put("mail.smtp.auth", "true");
	    properties.put("mail.smtp.socketFactory.port", "465");
	    properties.put("mail.smtp.socketFactory.class", "javax.net.ssl.SSLSocketFactory");
	    properties.put("mail.smtp.socketFactory.fallback", "false");
		
		
		Session session= Session.getInstance(properties,new Authenticator() {

			@Override
			protected PasswordAuthentication getPasswordAuthentication() {
				// TODO Auto-generated method stub
				return new PasswordAuthentication(from, "FlightBookKaro09@");
			}
			
	
		});
		
		session.setDebug(true);
		
		
		MimeMessage m = new MimeMessage(session);
		
		try {
			m.setFrom(from);
			m.addRecipient(Message.RecipientType.TO, new InternetAddress(to));
			m.setSubject(subject);
			m.setText(message);
			
			Transport.send(m);
			System.out.println("Message sent successfully");
			
			
			
		}catch(Exception e) {
			e.printStackTrace();
		}
		
		
 * */
