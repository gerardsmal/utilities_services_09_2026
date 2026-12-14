package com.betacom.ut.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.betacom.ut.dto.input.MailReq;
import com.betacom.ut.dto.output.ResponseDTO;
import com.betacom.ut.services.interfaces.IMailServices;
import com.betacom.ut.services.interfaces.IMessageServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("rest/utilities")
public class MailController {

	private final IMailServices mailS;
	private final IMessageServices   msgS;
	
	@PostMapping("user/mail/send")
	public ResponseEntity<ResponseDTO> send(@RequestBody (required = true) MailReq req) throws Exception{
		ResponseDTO r = new ResponseDTO(); 
			mailS.sendMail(req);
			r.setMsg(msgS.get("rest_created"));
		return ResponseEntity.ok(r);
	}
}
