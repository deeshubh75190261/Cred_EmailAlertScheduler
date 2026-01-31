package com.credentek.fantailpm.core;

import org.apache.logging.log4j.*;

import org.springframework.stereotype.Component;

@Component
public class Status {
	Status status  ;
 
	final static Logger log = LogManager.getLogger("Status");
	
	
	private int m_statusCode;
	private String m_statusMsg="";

	public Status() 
	{
		int m_statusCode = 0;
	
	}
	
	public Status(int code, String msg) 
	{

		 
		int m_statusCode = code;
		
		msg.concat(m_statusMsg);
	}
	 
	public Status SetStatus(int code, String msg) 
	{
		 m_statusCode = code;
		
		//below written code is part of code
		
		  m_statusMsg = msg ;
		
		 return status;
	}
	 
	
	public int GetCode() 
	{ 
		int code = m_statusCode;
		return code;
	}
	
	 public String  GetStatusMsg() 
	 {
		 
		String ans=m_statusMsg;
			return ans;
	 }


}
