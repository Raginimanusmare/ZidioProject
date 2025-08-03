package com.example.DTO;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
	public class StudentDTO {

		public Long id;
		public String name;
		public String email;
		public String phone;
		public String qualification;
		public String resumeleURL;
		public StudentDTO() {}
		public StudentDTO(Long id, String name, String email, String phone, String qualification, String resumeleURL) {
			super();
			this.id = id;
			this.name = name;
			this.email = email;
			this.phone = phone;
			this.qualification = qualification;
			this.resumeleURL = resumeleURL;
		}
		
		
		
		//public StudentDTO(Long id2,String name2,String email2,String phone2,String qualifiaction2,String resumeleURL2) {
			
		//	this.id=id;
		//	this.name=name;
		//	this.email=email;
		//	this.phone=phone;
			//this.qualification=qualification;
			//this.resumeleURL=resumeleURL;
			
		//}
		
	}


