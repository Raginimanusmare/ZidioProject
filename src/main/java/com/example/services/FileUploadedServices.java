package com.example.services;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import java.io.IOException;

@Service

public class FileUploadedServices {

	@Autowired
	private Cloudinary cloudinary;
	
	public String uploadFile(MultipartFile file) throws java.io.IOException{
		
		try {
			Map<String,Object> uploadResult = cloudinary.uploader().upload(file.getBytes(),ObjectUtils.emptyMap());
			return uploadResult.get("secure_url").toString();
		} catch (IOException e) {
			e.printStackTrace();
			throw new RuntimeException("Faild to upload files",e);
		}
		
	}

}


