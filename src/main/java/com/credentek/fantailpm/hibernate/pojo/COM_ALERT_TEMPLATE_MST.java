package com.credentek.fantailpm.hibernate.pojo;

import java.util.Date;

import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="COM_ALERT_TEMPLATE_MST")
public class COM_ALERT_TEMPLATE_MST {

	
	public COM_ALERT_TEMPLATE_MST() {
		
	}
	
	
	@Id
	private Long ALERT_ID;
	
	private String ALERT_TEMPLATE_ID;
	
	private String SMS_TEMPLATE_TEXT;
	
	private String MAKER_CD;
	
	private Date MAKER_DT;
	
	private String AUTHOR_CD;
	
	private Date AUTHOR_DT;
	
	private String AUTH_STATUS;
	
	private Integer LAST_CHANGE_ID;
	
	private String BANK_ID;
	
	private String LANGUAGE_CODE;
	
	private String LANGUAGE_DESC;
	
	private String MODULE;
	
	private String EMAIL_TEMPLATE_TEXT;
	
	private String ALERT_TEMPLATE_DESC ;
	
	private String FUNCTION_CODE ;
	
	private String DO_NOT_SEND_SMS;
	
	private String DO_NOT_SEND_EMAIL;
	
	private String EMAIL_SUBJECT_TEXT;
	
	private Date AUTHOR_CAL_DT;
	
	private String ACTIVE_FLAG;
	
	private Date MAKER_CAL_DT;

	public Long getALERT_ID() {
		return ALERT_ID;
	}

	public void setALERT_ID(Long aLERT_ID) {
		ALERT_ID = aLERT_ID;
	}

	public String getALERT_TEMPLATE_ID() {
		return ALERT_TEMPLATE_ID;
	}

	public void setALERT_TEMPLATE_ID(String aLERT_TEMPLATE_ID) {
		ALERT_TEMPLATE_ID = aLERT_TEMPLATE_ID;
	}

	public String getSMS_TEMPLATE_TEXT() {
		return SMS_TEMPLATE_TEXT;
	}

	public void setSMS_TEMPLATE_TEXT(String sMS_TEMPLATE_TEXT) {
		SMS_TEMPLATE_TEXT = sMS_TEMPLATE_TEXT;
	}

	public String getMAKER_CD() {
		return MAKER_CD;
	}

	public void setMAKER_CD(String mAKER_CD) {
		MAKER_CD = mAKER_CD;
	}

	public Date getMAKER_DT() {
		return MAKER_DT;
	}

	public void setMAKER_DT(Date mAKER_DT) {
		MAKER_DT = mAKER_DT;
	}

	public String getAUTHOR_CD() {
		return AUTHOR_CD;
	}

	public void setAUTHOR_CD(String aUTHOR_CD) {
		AUTHOR_CD = aUTHOR_CD;
	}

	public Date getAUTHOR_DT() {
		return AUTHOR_DT;
	}

	public void setAUTHOR_DT(Date aUTHOR_DT) {
		AUTHOR_DT = aUTHOR_DT;
	}

	public String getAUTH_STATUS() {
		return AUTH_STATUS;
	}

	public void setAUTH_STATUS(String aUTH_STATUS) {
		AUTH_STATUS = aUTH_STATUS;
	}

	public Integer getLAST_CHANGE_ID() {
		return LAST_CHANGE_ID;
	}

	public void setLAST_CHANGE_ID(Integer lAST_CHANGE_ID) {
		LAST_CHANGE_ID = lAST_CHANGE_ID;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public String getLANGUAGE_CODE() {
		return LANGUAGE_CODE;
	}

	public void setLANGUAGE_CODE(String lANGUAGE_CODE) {
		LANGUAGE_CODE = lANGUAGE_CODE;
	}

	public String getLANGUAGE_DESC() {
		return LANGUAGE_DESC;
	}

	public void setLANGUAGE_DESC(String lANGUAGE_DESC) {
		LANGUAGE_DESC = lANGUAGE_DESC;
	}

	public String getMODULE() {
		return MODULE;
	}

	public void setMODULE(String mODULE) {
		MODULE = mODULE;
	}

	public String getEMAIL_TEMPLATE_TEXT() {
		return EMAIL_TEMPLATE_TEXT;
	}

	public void setEMAIL_TEMPLATE_TEXT(String eMAIL_TEMPLATE_TEXT) {
		EMAIL_TEMPLATE_TEXT = eMAIL_TEMPLATE_TEXT;
	}

	public String getALERT_TEMPLATE_DESC() {
		return ALERT_TEMPLATE_DESC;
	}

	public void setALERT_TEMPLATE_DESC(String aLERT_TEMPLATE_DESC) {
		ALERT_TEMPLATE_DESC = aLERT_TEMPLATE_DESC;
	}

	public String getFUNCTION_CODE() {
		return FUNCTION_CODE;
	}

	public void setFUNCTION_CODE(String fUNCTION_CODE) {
		FUNCTION_CODE = fUNCTION_CODE;
	}

	public String getDO_NOT_SEND_SMS() {
		return DO_NOT_SEND_SMS;
	}

	public void setDO_NOT_SEND_SMS(String dO_NOT_SEND_SMS) {
		DO_NOT_SEND_SMS = dO_NOT_SEND_SMS;
	}

	public String getDO_NOT_SEND_EMAIL() {
		return DO_NOT_SEND_EMAIL;
	}

	public void setDO_NOT_SEND_EMAIL(String dO_NOT_SEND_EMAIL) {
		DO_NOT_SEND_EMAIL = dO_NOT_SEND_EMAIL;
	}

	public String getEMAIL_SUBJECT_TEXT() {
		return EMAIL_SUBJECT_TEXT;
	}

	public void setEMAIL_SUBJECT_TEXT(String eMAIL_SUBJECT_TEXT) {
		EMAIL_SUBJECT_TEXT = eMAIL_SUBJECT_TEXT;
	}

	public Date getAUTHOR_CAL_DT() {
		return AUTHOR_CAL_DT;
	}

	public void setAUTHOR_CAL_DT(Date aUTHOR_CAL_DT) {
		AUTHOR_CAL_DT = aUTHOR_CAL_DT;
	}

	public String getACTIVE_FLAG() {
		return ACTIVE_FLAG;
	}

	public void setACTIVE_FLAG(String aCTIVE_FLAG) {
		ACTIVE_FLAG = aCTIVE_FLAG;
	}

	public Date getMAKER_CAL_DT() {
		return MAKER_CAL_DT;
	}

	public void setMAKER_CAL_DT(Date mAKER_CAL_DT) {
		MAKER_CAL_DT = mAKER_CAL_DT;
	}
	
	
	
	
}
