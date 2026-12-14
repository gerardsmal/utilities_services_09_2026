package com.betacom.ut.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.betacom.ut.dto.output.ResponseDTO;
import com.betacom.ut.exceptions.AcademyException;
import com.betacom.ut.services.interfaces.IMessageServices;
import com.betacom.ut.services.interfaces.IUploadServices;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@RestController
@RequestMapping("rest/utilities")
public class UploadController {
	
	private final IMessageServices msgS;
	private final IUploadServices uplS;
	
	@PostMapping(value = "/admin/upload", consumes = "multipart/form-data")
	public ResponseEntity<ResponseDTO> uploadImage(
			@RequestParam MultipartFile file,
			@RequestParam Integer id) throws Exception {
		
		ResponseDTO r = new ResponseDTO();	 
		//  Test del content type: PNG, JPG GIF, ...
		if (file.getContentType() == null || !file.getContentType().startsWith("image/")) {
			throw new AcademyException("upload_invalid");
		}	 
		
		r.setMsg(uplS.saveImage(file, id));
		return ResponseEntity.ok(r);
			 
	}
	
	@GetMapping("/public/getUrl")
	public ResponseEntity<ResponseDTO> getUrl(@RequestParam (required = true) String filename) 
			throws  Exception{
		ResponseDTO r = new ResponseDTO();
		r.setMsg(uplS.buildUrl(filename));
		return ResponseEntity.ok(r);
	}
}
