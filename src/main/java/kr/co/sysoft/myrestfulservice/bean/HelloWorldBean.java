package kr.co.sysoft.myrestfulservice.bean;

import lombok.Data;

@Data
public class HelloWorldBean {
	
	private String message;

	public HelloWorldBean(String message) {
		// TODO Auto-generated constructor stub
		this.message = message;
	}

}
