package com.betacom.ut.services.interfaces;

import com.betacom.ut.dto.input.MailReq;

public interface IMailServices {
	void sendMail(MailReq req) throws Exception;
}
