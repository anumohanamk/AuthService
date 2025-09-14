package com.retail.auth.pojo;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

public class Error {
	
	private String errorMessage;
	private int errorStatusCode;
	
	public Error(String errorMessage,int errorStatusCode){
		this.errorMessage=errorMessage;
		this.errorStatusCode=errorStatusCode;
	}
	
	public String getErrorMessage() {
		return errorMessage;
	}
	public void setErrorMessage(String errorMessage) {
		this.errorMessage = errorMessage;
	}
	public int getErrorStatusCode() {
		return errorStatusCode;
	}
	public void setErrorStatusCode(int errorStatusCode) {
		this.errorStatusCode = errorStatusCode;
	}
	
	

}
