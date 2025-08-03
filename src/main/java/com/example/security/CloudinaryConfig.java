package com.example.security;

import org.springframework.context.annotation.Configuration;

import com.cloudinary.Cloudinary;
import com.cloudinary.utils.ObjectUtils;

import io.netty.util.internal.ObjectUtil;
@Configuration
public class CloudinaryConfig {
	
	public Cloudinary cloudinary() {
		return new Cloudinary(ObjectUtils.asMap(
				"cloud_name","your_cloud_name","api_key","your_api_key","api_secret","our_api_secret","secure",true));
	}
	

}
