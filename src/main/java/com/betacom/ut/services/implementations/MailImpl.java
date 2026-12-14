package com.betacom.ut.services.implementations;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import com.betacom.ut.dto.input.MailReq;
import com.betacom.ut.exceptions.AcademyException;
import com.betacom.ut.services.interfaces.IMailServices;

import jakarta.mail.internet.MimeMessage;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@RequiredArgsConstructor
@Service
public class MailImpl implements IMailServices{
	private final JavaMailSender mailSender;

	@Value("${app.sender}")
	private String senderAddress;
	
	@Override
	public void sendMail(MailReq req) throws Exception {
		log.debug("sendMail {}", req);
		
		if (req.getTo() == null || req.getOggetto() == null || req.getBody() == null)
			throw new AcademyException("mail_error");
		
		MimeMessage mimeMessage = mailSender.createMimeMessage();
		MimeMessageHelper helper = new MimeMessageHelper(mimeMessage,true, "UTF-8");
		
		helper.setTo(req.getTo());
		helper.setFrom(senderAddress);
		helper.setSubject(req.getOggetto());
		helper.setText(req.getBody(), true);
		mailSender.send(mimeMessage);
		log.debug("dopo  send");
		
		
		
	}
	
	
}
