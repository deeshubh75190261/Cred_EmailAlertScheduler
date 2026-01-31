package com.credentek.fantailpm.hibernate.pojo;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="FTP_AGENT_MST")
public class FTP_AGENT_MST {

	
	public FTP_AGENT_MST() {

	}
	
	@Id
	private Long AGENT_SERVER_ID;
	
	private String MACHINE_NAME;
	
	private String MACHINE_IP;
	
	private String MACHINE_OS;
	
	private String BANK_ID;
	
	private Integer CPU_COUNT;
	
	private Integer AGENT_PORT_NO;
	
	private String AGENT_ID;
	
	private String AGENT_VERSION;
	
	private Long MEMORY_SIZE;
	
	private Integer DATA_PORT_FROM;
	
	private Integer DATA_PORT_TO;
	
	private String FTP_DIR1_ACTIVE_FLAG;
	
	private String FTP_DIR1_PATH;
	
	private String FTP_DIR1_USAGE;
	
	private String FTP_DIR2_ACTIVE_FLAG;
	
	private String FTP_DIR2_PATH;
	
	private String FTP_DIR2_USAGE;
	
	private String FTP_DIR3_ACTIVE_FLAG;
	
	private String FTP_DIR3_PATH;
	
	private String FTP_DIR3_USAGE;
	
	private String FTP_DIR4_ACTIVE_FLAG;
	
	private String FTP_DIR4_PATH;
	
	private String FTP_DIR4_USAGE;
	
	private String FTP_DIR5_ACTIVE_FLAG;
	
	private String FTP_DIR5_PATH;
	
	private String FTP_DIR5_USAGE;
	
	private String LATENCY;
	
	private String OUTSIDE_NETWORK_FLAG;
	
	private String ACTIVE_FLAG;
	
	private String MAKER_CD;
	
	private Date MAKER_DT;
	
	private Date MAKER_CAL_DT;
	
	private String AUTHOR_CD;
	
	private Date AUTHOR_DT;
	
	private Date AUTHOR_CAL_DT;
	
	private String AUTH_STATUS;
	
	private Integer LAST_CHANGE_ID;
	
	private String ENCRYPTION_KEY;
	
	private String ENCRYPTION_LENGTH;
	
	private String ENCRYPTION_TYPE;
	
	private Long MOBILE_NO;
	
	private String RESOURCE_CHK_FAIL_ALERT;
	
	private String FILE_TRANSFER_FAIL_ALERT;
	
	private String TRANSFER_TIMEOUT_ALERT;
	
	private String FILE_TRANSFER_SUCCESS_ALERT;
	
	private String EMAIL_ID;
	
	private String USER_NAME;
	
	private String MAC_ADDRESS;
	
	private String FTP_DIR6_ACTIVE_FLAG;
	
	private String FTP_DIR6_PATH;
	
	private String FTP_DIR6_USAGE;
	
	private String FTP_DIR7_ACTIVE_FLAG;
	
	private String FTP_DIR7_PATH;
	
	private String FTP_DIR7_USAGE;
	
	private String FTP_DIR8_ACTIVE_FLAG;
	
	private String FTP_DIR8_PATH;
	
	private String FTP_DIR8_USAGE;
	
	private String FTP_DIR9_ACTIVE_FLAG;
	
	private String FTP_DIR9_PATH;
	
	private String FTP_DIR9_USAGE;
	
	private String FTP_DIR10_ACTIVE_FLAG;
	
	private String FTP_DIR10_PATH;
	
	private String FTP_DIR10_USAGE;
	
	private String AGENT_TYPE;
	
	private String SEND_ALERT_TO;
	
	private String VERSION_UPGRADE_STATUS;
	
	private String	BIN_AREA_PATH;
	
	private String NEXT_VERSION_ID;
	
	private Date NEXT_VERSION_DATE;
	
	private Date NEXT_VERSION_CHECK_DATE;
	
	private Integer FTP_DIR1_CAN_ID;
	
	private Integer FTP_DIR2_CAN_ID;
	
	private Integer FTP_DIR3_CAN_ID;
	
	private Integer FTP_DIR4_CAN_ID;
	
	private Integer FTP_DIR5_CAN_ID;
	
	private Integer FTP_DIR6_CAN_ID;
	
	private Integer FTP_DIR7_CAN_ID;
	
	private Integer FTP_DIR8_CAN_ID;
	
	private Integer FTP_DIR9_CAN_ID;
	
	private Integer FTP_DIR10_CAN_ID;
	
	private Double FREE_DISK_SPACE;
	
	private Integer NETWORK_TYPE;
	
	private String DMZ_NETWORK_FLAG;
	
	private String DMZ_IP;
	
	private String SFTP_FINGER_PRINT;
	
	private String SFTP_USER_ID;
	
	private String SFTP_PASSWORD;
	
	private String PTRU_AGENT_IP ;
	
	private String CHANNEL_ENCRYPT_FLAG;
	
	private String PTRU_AGENT_FLAG;
	
	private Integer PTRU_AGENT_PORT;
	
	private String SFTP_KEY;
	
	private String WEB_AGENT_FLAG ;
	
	private String ENCRYPT_AT_REST_FLAG;
	
	private String ENC_AT_REST_PUBLIC_KEY;
	
	private String CC_EMAIL_ID ;
	
	private String FQDN_NAME;
	
	private String LICENSED_KEY ;
	
	private String AGENT_TYPE_FLAG ;
	
	private String MACHINE_IP_DR_FLAG;
	
	private String MACHINE_IP_DR;
	
	private String FQDN_FLAG;
	
	private String AP_FLAG;
	
	private String HEALTH_CHECK_REF;

	private String DMZ_FQDN; //Added by Ashutosh on 22-Aug-2019 for handling FQDN in DMZ mode.
	//Added by Parveen on 18-05-2020 for Handling Internal DMZ ip
	
	private Date LAST_KEY_RENEW_DATE;

	private Date KEY_EXPIRY_DATE;

	private String KEY_PROVIDER;

	private String KEY_ENC_FLAG;
	
	private String HOUSEKEEPING;
	
	private String DMZ_INTERNAL_IP;
	
	@Column(name = "PERSON_NAME")
	private String PERSON_NAME;

	@Column(name = "ORGANIZATION_UNIT")
	private String ORGANIZATION_UNIT;

	@Column(name = "CITY")
	private String CITY;

	@Column(name = "STATE")
	private String STATE;

	@Column(name = "COUNTRY_CODE")
	private String COUNTRY_CODE;

	@Column(name = "COMPANY_NAME")
	private String COMPANY_NAME;

	@Column(name = "CERT_EMAIL_ID")
	private String CERT_EMAIL_ID;

	@Column(name = "CERT_MOBILE_NO")
	private String CERT_MOBILE_NO;

	@Column(name = "CERTIFICATION_TYPE")
	private String CERTIFICATION_TYPE;
	
	@Column(name = "SFTP_TYPE")
    private String SFTP_TYPE;
	
	@Column(name = "SFTP_PROTOCOL")
    private String SFTP_PROTOCOL;


	public String getSFTP_TYPE() {
		return SFTP_TYPE;
	}

	public void setSFTP_TYPE(String sFTP_TYPE) {
		SFTP_TYPE = sFTP_TYPE;
	}

	public String getSFTP_PROTOCOL() {
		return SFTP_PROTOCOL;
	}

	public void setSFTP_PROTOCOL(String sFTP_PROTOCOL) {
		SFTP_PROTOCOL = sFTP_PROTOCOL;
	}

	public String getPERSON_NAME() {
		return PERSON_NAME;
	}

	public void setPERSON_NAME(String pERSON_NAME) {
		PERSON_NAME = pERSON_NAME;
	}

	public String getORGANIZATION_UNIT() {
		return ORGANIZATION_UNIT;
	}

	public void setORGANIZATION_UNIT(String oRGANIZATION_UNIT) {
		ORGANIZATION_UNIT = oRGANIZATION_UNIT;
	}

	public String getCITY() {
		return CITY;
	}

	public void setCITY(String cITY) {
		CITY = cITY;
	}

	public String getSTATE() {
		return STATE;
	}

	public void setSTATE(String sTATE) {
		STATE = sTATE;
	}

	public String getCOUNTRY_CODE() {
		return COUNTRY_CODE;
	}

	public void setCOUNTRY_CODE(String cOUNTRY_CODE) {
		COUNTRY_CODE = cOUNTRY_CODE;
	}

	public String getCOMPANY_NAME() {
		return COMPANY_NAME;
	}

	public void setCOMPANY_NAME(String cOMPANY_NAME) {
		COMPANY_NAME = cOMPANY_NAME;
	}

	public String getCERT_EMAIL_ID() {
		return CERT_EMAIL_ID;
	}

	public void setCERT_EMAIL_ID(String cERT_EMAIL_ID) {
		CERT_EMAIL_ID = cERT_EMAIL_ID;
	}

	public String getCERT_MOBILE_NO() {
		return CERT_MOBILE_NO;
	}

	public void setCERT_MOBILE_NO(String cERT_MOBILE_NO) {
		CERT_MOBILE_NO = cERT_MOBILE_NO;
	}

	public String getCERTIFICATION_TYPE() {
		return CERTIFICATION_TYPE;
	}

	public void setCERTIFICATION_TYPE(String cERTIFICATION_TYPE) {
		CERTIFICATION_TYPE = cERTIFICATION_TYPE;
	}

	public String getACTIVATION_CODE() {
		return ACTIVATION_CODE;
	}

	public void setACTIVATION_CODE(String aCTIVATION_CODE) {
		ACTIVATION_CODE = aCTIVATION_CODE;
	}

	@Column(name = "ACTIVATION_CODE")
	private String ACTIVATION_CODE;

	
	

	
	public Date getLAST_KEY_RENEW_DATE() {
		return LAST_KEY_RENEW_DATE;
	}

	public void setLAST_KEY_RENEW_DATE(Date lAST_KEY_RENEW_DATE) {
		LAST_KEY_RENEW_DATE = lAST_KEY_RENEW_DATE;
	}

	public Date getKEY_EXPIRY_DATE() {
		return KEY_EXPIRY_DATE;
	}

	public void setKEY_EXPIRY_DATE(Date kEY_EXPIRY_DATE) {
		KEY_EXPIRY_DATE = kEY_EXPIRY_DATE;
	}

	public String getKEY_PROVIDER() {
		return KEY_PROVIDER;
	}

	public void setKEY_PROVIDER(String kEY_PROVIDER) {
		KEY_PROVIDER = kEY_PROVIDER;
	}

	public String getKEY_ENC_FLAG() {
		return KEY_ENC_FLAG;
	}

	public void setKEY_ENC_FLAG(String kEY_ENC_FLAG) {
		KEY_ENC_FLAG = kEY_ENC_FLAG;
	}

	public String getHOUSEKEEPING() {
		return HOUSEKEEPING;
	}

	public void setHOUSEKEEPING(String hOUSEKEEPING) {
		HOUSEKEEPING = hOUSEKEEPING;
	}

	public String getDMZ_INTERNAL_IP() {
		return DMZ_INTERNAL_IP;
	}

	public void setDMZ_INTERNAL_IP(String dMZ_INTERNAL_IP) {
		DMZ_INTERNAL_IP = dMZ_INTERNAL_IP;
	}

	public String getHEALTH_CHECK_REF() {
		return HEALTH_CHECK_REF;
	}

	public void setHEALTH_CHECK_REF(String hEALTH_CHECK_REF) {
		HEALTH_CHECK_REF = hEALTH_CHECK_REF;
	}

	public String getAP_FLAG() {
		return AP_FLAG;
	}

	public void setAP_FLAG(String aP_FLAG) {
		AP_FLAG = aP_FLAG;
	}

	public String getMACHINE_IP_DR_FLAG() {
		return MACHINE_IP_DR_FLAG;
	}

	public void setMACHINE_IP_DR_FLAG(String mACHINE_IP_DR_FLAG) {
		MACHINE_IP_DR_FLAG = mACHINE_IP_DR_FLAG;
	}

	public String getMACHINE_IP_DR() {
		return MACHINE_IP_DR;
	}

	public void setMACHINE_IP_DR(String mACHINE_IP_DR) {
		MACHINE_IP_DR = mACHINE_IP_DR;
	}

	public String getFQDN_FLAG() {
		return FQDN_FLAG;
	}

	public void setFQDN_FLAG(String fQDN_FLAG) {
		FQDN_FLAG = fQDN_FLAG;
	}

	public Long getAGENT_SERVER_ID() {
		return AGENT_SERVER_ID;
	}

	public void setAGENT_SERVER_ID(Long aGENT_SERVER_ID) {
		AGENT_SERVER_ID = aGENT_SERVER_ID;
	}

	public String getMACHINE_NAME() {
		return MACHINE_NAME;
	}

	public void setMACHINE_NAME(String mACHINE_NAME) {
		MACHINE_NAME = mACHINE_NAME;
	}

	public String getMACHINE_IP() {
		return MACHINE_IP;
	}

	public void setMACHINE_IP(String mACHINE_IP) {
		MACHINE_IP = mACHINE_IP;
	}

	public String getMACHINE_OS() {
		return MACHINE_OS;
	}

	public void setMACHINE_OS(String mACHINE_OS) {
		MACHINE_OS = mACHINE_OS;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public Integer getCPU_COUNT() {
		return CPU_COUNT;
	}

	public void setCPU_COUNT(Integer cPU_COUNT) {
		CPU_COUNT = cPU_COUNT;
	}

	public Integer getAGENT_PORT_NO() {
		return AGENT_PORT_NO;
	}

	public void setAGENT_PORT_NO(Integer aGENT_PORT_NO) {
		AGENT_PORT_NO = aGENT_PORT_NO;
	}

	public String getAGENT_ID() {
		return AGENT_ID;
	}

	public void setAGENT_ID(String aGENT_ID) {
		AGENT_ID = aGENT_ID;
	}

	public String getAGENT_VERSION() {
		return AGENT_VERSION;
	}

	public void setAGENT_VERSION(String aGENT_VERSION) {
		AGENT_VERSION = aGENT_VERSION;
	}

	public Long getMEMORY_SIZE() {
		return MEMORY_SIZE;
	}

	public void setMEMORY_SIZE(Long mEMORY_SIZE) {
		MEMORY_SIZE = mEMORY_SIZE;
	}

	public Integer getDATA_PORT_FROM() {
		return DATA_PORT_FROM;
	}

	public void setDATA_PORT_FROM(Integer dATA_PORT_FROM) {
		DATA_PORT_FROM = dATA_PORT_FROM;
	}

	public Integer getDATA_PORT_TO() {
		return DATA_PORT_TO;
	}

	public void setDATA_PORT_TO(Integer dATA_PORT_TO) {
		DATA_PORT_TO = dATA_PORT_TO;
	}

	public String getFTP_DIR1_ACTIVE_FLAG() {
		return FTP_DIR1_ACTIVE_FLAG;
	}

	public void setFTP_DIR1_ACTIVE_FLAG(String fTP_DIR1_ACTIVE_FLAG) {
		FTP_DIR1_ACTIVE_FLAG = fTP_DIR1_ACTIVE_FLAG;
	}

	public String getFTP_DIR1_PATH() {
		return FTP_DIR1_PATH;
	}

	public void setFTP_DIR1_PATH(String fTP_DIR1_PATH) {
		FTP_DIR1_PATH = fTP_DIR1_PATH;
	}

	public String getFTP_DIR1_USAGE() {
		return FTP_DIR1_USAGE;
	}

	public void setFTP_DIR1_USAGE(String fTP_DIR1_USAGE) {
		FTP_DIR1_USAGE = fTP_DIR1_USAGE;
	}

	public String getFTP_DIR2_ACTIVE_FLAG() {
		return FTP_DIR2_ACTIVE_FLAG;
	}

	public void setFTP_DIR2_ACTIVE_FLAG(String fTP_DIR2_ACTIVE_FLAG) {
		FTP_DIR2_ACTIVE_FLAG = fTP_DIR2_ACTIVE_FLAG;
	}

	public String getFTP_DIR2_PATH() {
		return FTP_DIR2_PATH;
	}

	public void setFTP_DIR2_PATH(String fTP_DIR2_PATH) {
		FTP_DIR2_PATH = fTP_DIR2_PATH;
	}

	public String getFTP_DIR2_USAGE() {
		return FTP_DIR2_USAGE;
	}

	public void setFTP_DIR2_USAGE(String fTP_DIR2_USAGE) {
		FTP_DIR2_USAGE = fTP_DIR2_USAGE;
	}

	public String getFTP_DIR3_ACTIVE_FLAG() {
		return FTP_DIR3_ACTIVE_FLAG;
	}

	public void setFTP_DIR3_ACTIVE_FLAG(String fTP_DIR3_ACTIVE_FLAG) {
		FTP_DIR3_ACTIVE_FLAG = fTP_DIR3_ACTIVE_FLAG;
	}

	public String getFTP_DIR3_PATH() {
		return FTP_DIR3_PATH;
	}

	public void setFTP_DIR3_PATH(String fTP_DIR3_PATH) {
		FTP_DIR3_PATH = fTP_DIR3_PATH;
	}

	public String getFTP_DIR3_USAGE() {
		return FTP_DIR3_USAGE;
	}

	public void setFTP_DIR3_USAGE(String fTP_DIR3_USAGE) {
		FTP_DIR3_USAGE = fTP_DIR3_USAGE;
	}

	public String getFTP_DIR4_ACTIVE_FLAG() {
		return FTP_DIR4_ACTIVE_FLAG;
	}

	public void setFTP_DIR4_ACTIVE_FLAG(String fTP_DIR4_ACTIVE_FLAG) {
		FTP_DIR4_ACTIVE_FLAG = fTP_DIR4_ACTIVE_FLAG;
	}

	public String getFTP_DIR4_PATH() {
		return FTP_DIR4_PATH;
	}

	public void setFTP_DIR4_PATH(String fTP_DIR4_PATH) {
		FTP_DIR4_PATH = fTP_DIR4_PATH;
	}

	public String getFTP_DIR4_USAGE() {
		return FTP_DIR4_USAGE;
	}

	public void setFTP_DIR4_USAGE(String fTP_DIR4_USAGE) {
		FTP_DIR4_USAGE = fTP_DIR4_USAGE;
	}

	public String getFTP_DIR5_ACTIVE_FLAG() {
		return FTP_DIR5_ACTIVE_FLAG;
	}

	public void setFTP_DIR5_ACTIVE_FLAG(String fTP_DIR5_ACTIVE_FLAG) {
		FTP_DIR5_ACTIVE_FLAG = fTP_DIR5_ACTIVE_FLAG;
	}

	public String getFTP_DIR5_PATH() {
		return FTP_DIR5_PATH;
	}

	public void setFTP_DIR5_PATH(String fTP_DIR5_PATH) {
		FTP_DIR5_PATH = fTP_DIR5_PATH;
	}

	public String getFTP_DIR5_USAGE() {
		return FTP_DIR5_USAGE;
	}

	public void setFTP_DIR5_USAGE(String fTP_DIR5_USAGE) {
		FTP_DIR5_USAGE = fTP_DIR5_USAGE;
	}

	public String getLATENCY() {
		return LATENCY;
	}

	public void setLATENCY(String lATENCY) {
		LATENCY = lATENCY;
	}

	public String getOUTSIDE_NETWORK_FLAG() {
		return OUTSIDE_NETWORK_FLAG;
	}

	public void setOUTSIDE_NETWORK_FLAG(String oUTSIDE_NETWORK_FLAG) {
		OUTSIDE_NETWORK_FLAG = oUTSIDE_NETWORK_FLAG;
	}

	public String getACTIVE_FLAG() {
		return ACTIVE_FLAG;
	}

	public void setACTIVE_FLAG(String aCTIVE_FLAG) {
		ACTIVE_FLAG = aCTIVE_FLAG;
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

	public Date getMAKER_CAL_DT() {
		return MAKER_CAL_DT;
	}

	public void setMAKER_CAL_DT(Date mAKER_CAL_DT) {
		MAKER_CAL_DT = mAKER_CAL_DT;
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

	public Date getAUTHOR_CAL_DT() {
		return AUTHOR_CAL_DT;
	}

	public void setAUTHOR_CAL_DT(Date aUTHOR_CAL_DT) {
		AUTHOR_CAL_DT = aUTHOR_CAL_DT;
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

	public String getENCRYPTION_KEY() {
		return ENCRYPTION_KEY;
	}

	public void setENCRYPTION_KEY(String eNCRYPTION_KEY) {
		ENCRYPTION_KEY = eNCRYPTION_KEY;
	}

	public String getENCRYPTION_LENGTH() {
		return ENCRYPTION_LENGTH;
	}

	public void setENCRYPTION_LENGTH(String eNCRYPTION_LENGTH) {
		ENCRYPTION_LENGTH = eNCRYPTION_LENGTH;
	}

	public String getENCRYPTION_TYPE() {
		return ENCRYPTION_TYPE;
	}

	public void setENCRYPTION_TYPE(String eNCRYPTION_TYPE) {
		ENCRYPTION_TYPE = eNCRYPTION_TYPE;
	}

	public Long getMOBILE_NO() {
		return MOBILE_NO;
	}

	public void setMOBILE_NO(Long mOBILE_NO) {
		MOBILE_NO = mOBILE_NO;
	}

	public String getRESOURCE_CHK_FAIL_ALERT() {
		return RESOURCE_CHK_FAIL_ALERT;
	}

	public void setRESOURCE_CHK_FAIL_ALERT(String rESOURCE_CHK_FAIL_ALERT) {
		RESOURCE_CHK_FAIL_ALERT = rESOURCE_CHK_FAIL_ALERT;
	}

	public String getFILE_TRANSFER_FAIL_ALERT() {
		return FILE_TRANSFER_FAIL_ALERT;
	}

	public void setFILE_TRANSFER_FAIL_ALERT(String fILE_TRANSFER_FAIL_ALERT) {
		FILE_TRANSFER_FAIL_ALERT = fILE_TRANSFER_FAIL_ALERT;
	}

	public String getTRANSFER_TIMEOUT_ALERT() {
		return TRANSFER_TIMEOUT_ALERT;
	}

	public void setTRANSFER_TIMEOUT_ALERT(String tRANSFER_TIMEOUT_ALERT) {
		TRANSFER_TIMEOUT_ALERT = tRANSFER_TIMEOUT_ALERT;
	}

	public String getFILE_TRANSFER_SUCCESS_ALERT() {
		return FILE_TRANSFER_SUCCESS_ALERT;
	}

	public void setFILE_TRANSFER_SUCCESS_ALERT(String fILE_TRANSFER_SUCCESS_ALERT) {
		FILE_TRANSFER_SUCCESS_ALERT = fILE_TRANSFER_SUCCESS_ALERT;
	}

	public String getEMAIL_ID() {
		return EMAIL_ID;
	}

	public void setEMAIL_ID(String eMAIL_ID) {
		EMAIL_ID = eMAIL_ID;
	}

	public String getUSER_NAME() {
		return USER_NAME;
	}

	public void setUSER_NAME(String uSER_NAME) {
		USER_NAME = uSER_NAME;
	}

	public String getMAC_ADDRESS() {
		return MAC_ADDRESS;
	}

	public void setMAC_ADDRESS(String mAC_ADDRESS) {
		MAC_ADDRESS = mAC_ADDRESS;
	}

	public String getFTP_DIR6_ACTIVE_FLAG() {
		return FTP_DIR6_ACTIVE_FLAG;
	}

	public void setFTP_DIR6_ACTIVE_FLAG(String fTP_DIR6_ACTIVE_FLAG) {
		FTP_DIR6_ACTIVE_FLAG = fTP_DIR6_ACTIVE_FLAG;
	}

	public String getFTP_DIR6_PATH() {
		return FTP_DIR6_PATH;
	}

	public void setFTP_DIR6_PATH(String fTP_DIR6_PATH) {
		FTP_DIR6_PATH = fTP_DIR6_PATH;
	}

	public String getFTP_DIR6_USAGE() {
		return FTP_DIR6_USAGE;
	}

	public void setFTP_DIR6_USAGE(String fTP_DIR6_USAGE) {
		FTP_DIR6_USAGE = fTP_DIR6_USAGE;
	}

	public String getFTP_DIR7_ACTIVE_FLAG() {
		return FTP_DIR7_ACTIVE_FLAG;
	}

	public void setFTP_DIR7_ACTIVE_FLAG(String fTP_DIR7_ACTIVE_FLAG) {
		FTP_DIR7_ACTIVE_FLAG = fTP_DIR7_ACTIVE_FLAG;
	}

	public String getFTP_DIR7_PATH() {
		return FTP_DIR7_PATH;
	}

	public void setFTP_DIR7_PATH(String fTP_DIR7_PATH) {
		FTP_DIR7_PATH = fTP_DIR7_PATH;
	}

	public String getFTP_DIR7_USAGE() {
		return FTP_DIR7_USAGE;
	}

	public void setFTP_DIR7_USAGE(String fTP_DIR7_USAGE) {
		FTP_DIR7_USAGE = fTP_DIR7_USAGE;
	}

	public String getFTP_DIR8_ACTIVE_FLAG() {
		return FTP_DIR8_ACTIVE_FLAG;
	}

	public void setFTP_DIR8_ACTIVE_FLAG(String fTP_DIR8_ACTIVE_FLAG) {
		FTP_DIR8_ACTIVE_FLAG = fTP_DIR8_ACTIVE_FLAG;
	}

	public String getFTP_DIR8_PATH() {
		return FTP_DIR8_PATH;
	}

	public void setFTP_DIR8_PATH(String fTP_DIR8_PATH) {
		FTP_DIR8_PATH = fTP_DIR8_PATH;
	}

	public String getFTP_DIR8_USAGE() {
		return FTP_DIR8_USAGE;
	}

	public void setFTP_DIR8_USAGE(String fTP_DIR8_USAGE) {
		FTP_DIR8_USAGE = fTP_DIR8_USAGE;
	}

	public String getFTP_DIR9_ACTIVE_FLAG() {
		return FTP_DIR9_ACTIVE_FLAG;
	}

	public void setFTP_DIR9_ACTIVE_FLAG(String fTP_DIR9_ACTIVE_FLAG) {
		FTP_DIR9_ACTIVE_FLAG = fTP_DIR9_ACTIVE_FLAG;
	}

	public String getFTP_DIR9_PATH() {
		return FTP_DIR9_PATH;
	}

	public void setFTP_DIR9_PATH(String fTP_DIR9_PATH) {
		FTP_DIR9_PATH = fTP_DIR9_PATH;
	}

	public String getFTP_DIR9_USAGE() {
		return FTP_DIR9_USAGE;
	}

	public void setFTP_DIR9_USAGE(String fTP_DIR9_USAGE) {
		FTP_DIR9_USAGE = fTP_DIR9_USAGE;
	}

	public String getFTP_DIR10_ACTIVE_FLAG() {
		return FTP_DIR10_ACTIVE_FLAG;
	}

	public void setFTP_DIR10_ACTIVE_FLAG(String fTP_DIR10_ACTIVE_FLAG) {
		FTP_DIR10_ACTIVE_FLAG = fTP_DIR10_ACTIVE_FLAG;
	}

	public String getFTP_DIR10_PATH() {
		return FTP_DIR10_PATH;
	}

	public void setFTP_DIR10_PATH(String fTP_DIR10_PATH) {
		FTP_DIR10_PATH = fTP_DIR10_PATH;
	}

	public String getFTP_DIR10_USAGE() {
		return FTP_DIR10_USAGE;
	}

	public void setFTP_DIR10_USAGE(String fTP_DIR10_USAGE) {
		FTP_DIR10_USAGE = fTP_DIR10_USAGE;
	}

	public String getAGENT_TYPE() {
		return AGENT_TYPE;
	}

	public void setAGENT_TYPE(String aGENT_TYPE) {
		AGENT_TYPE = aGENT_TYPE;
	}

	public String getSEND_ALERT_TO() {
		return SEND_ALERT_TO;
	}

	public void setSEND_ALERT_TO(String sEND_ALERT_TO) {
		SEND_ALERT_TO = sEND_ALERT_TO;
	}

	public String getVERSION_UPGRADE_STATUS() {
		return VERSION_UPGRADE_STATUS;
	}

	public void setVERSION_UPGRADE_STATUS(String vERSION_UPGRADE_STATUS) {
		VERSION_UPGRADE_STATUS = vERSION_UPGRADE_STATUS;
	}

	public String getBIN_AREA_PATH() {
		return BIN_AREA_PATH;
	}

	public void setBIN_AREA_PATH(String bIN_AREA_PATH) {
		BIN_AREA_PATH = bIN_AREA_PATH;
	}

	public String getNEXT_VERSION_ID() {
		return NEXT_VERSION_ID;
	}

	public void setNEXT_VERSION_ID(String nEXT_VERSION_ID) {
		NEXT_VERSION_ID = nEXT_VERSION_ID;
	}

	public Date getNEXT_VERSION_DATE() {
		return NEXT_VERSION_DATE;
	}

	public void setNEXT_VERSION_DATE(Date nEXT_VERSION_DATE) {
		NEXT_VERSION_DATE = nEXT_VERSION_DATE;
	}

	public Date getNEXT_VERSION_CHECK_DATE() {
		return NEXT_VERSION_CHECK_DATE;
	}

	public void setNEXT_VERSION_CHECK_DATE(Date nEXT_VERSION_CHECK_DATE) {
		NEXT_VERSION_CHECK_DATE = nEXT_VERSION_CHECK_DATE;
	}

	public Integer getFTP_DIR1_CAN_ID() {
		return FTP_DIR1_CAN_ID;
	}

	public void setFTP_DIR1_CAN_ID(Integer fTP_DIR1_CAN_ID) {
		FTP_DIR1_CAN_ID = fTP_DIR1_CAN_ID;
	}

	public Integer getFTP_DIR2_CAN_ID() {
		return FTP_DIR2_CAN_ID;
	}

	public void setFTP_DIR2_CAN_ID(Integer fTP_DIR2_CAN_ID) {
		FTP_DIR2_CAN_ID = fTP_DIR2_CAN_ID;
	}

	public Integer getFTP_DIR3_CAN_ID() {
		return FTP_DIR3_CAN_ID;
	}

	public void setFTP_DIR3_CAN_ID(Integer fTP_DIR3_CAN_ID) {
		FTP_DIR3_CAN_ID = fTP_DIR3_CAN_ID;
	}

	public Integer getFTP_DIR4_CAN_ID() {
		return FTP_DIR4_CAN_ID;
	}

	public void setFTP_DIR4_CAN_ID(Integer fTP_DIR4_CAN_ID) {
		FTP_DIR4_CAN_ID = fTP_DIR4_CAN_ID;
	}

	public Integer getFTP_DIR5_CAN_ID() {
		return FTP_DIR5_CAN_ID;
	}

	public void setFTP_DIR5_CAN_ID(Integer fTP_DIR5_CAN_ID) {
		FTP_DIR5_CAN_ID = fTP_DIR5_CAN_ID;
	}

	public Integer getFTP_DIR6_CAN_ID() {
		return FTP_DIR6_CAN_ID;
	}

	public void setFTP_DIR6_CAN_ID(Integer fTP_DIR6_CAN_ID) {
		FTP_DIR6_CAN_ID = fTP_DIR6_CAN_ID;
	}

	public Integer getFTP_DIR7_CAN_ID() {
		return FTP_DIR7_CAN_ID;
	}

	public void setFTP_DIR7_CAN_ID(Integer fTP_DIR7_CAN_ID) {
		FTP_DIR7_CAN_ID = fTP_DIR7_CAN_ID;
	}

	public Integer getFTP_DIR8_CAN_ID() {
		return FTP_DIR8_CAN_ID;
	}

	public void setFTP_DIR8_CAN_ID(Integer fTP_DIR8_CAN_ID) {
		FTP_DIR8_CAN_ID = fTP_DIR8_CAN_ID;
	}

	public Integer getFTP_DIR9_CAN_ID() {
		return FTP_DIR9_CAN_ID;
	}

	public void setFTP_DIR9_CAN_ID(Integer fTP_DIR9_CAN_ID) {
		FTP_DIR9_CAN_ID = fTP_DIR9_CAN_ID;
	}

	public Integer getFTP_DIR10_CAN_ID() {
		return FTP_DIR10_CAN_ID;
	}

	public void setFTP_DIR10_CAN_ID(Integer fTP_DIR10_CAN_ID) {
		FTP_DIR10_CAN_ID = fTP_DIR10_CAN_ID;
	}

	public Double getFREE_DISK_SPACE() {
		return FREE_DISK_SPACE;
	}

	public void setFREE_DISK_SPACE(Double fREE_DISK_SPACE) {
		FREE_DISK_SPACE = fREE_DISK_SPACE;
	}

	public Integer getNETWORK_TYPE() {
		return NETWORK_TYPE;
	}

	public void setNETWORK_TYPE(Integer nETWORK_TYPE) {
		NETWORK_TYPE = nETWORK_TYPE;
	}

	public String getDMZ_NETWORK_FLAG() {
		return DMZ_NETWORK_FLAG;
	}

	public void setDMZ_NETWORK_FLAG(String dMZ_NETWORK_FLAG) {
		DMZ_NETWORK_FLAG = dMZ_NETWORK_FLAG;
	}

	public String getDMZ_IP() {
		return DMZ_IP;
	}

	public void setDMZ_IP(String dMZ_IP) {
		DMZ_IP = dMZ_IP;
	}

	public String getSFTP_FINGER_PRINT() {
		return SFTP_FINGER_PRINT;
	}

	public void setSFTP_FINGER_PRINT(String sFTP_FINGER_PRINT) {
		SFTP_FINGER_PRINT = sFTP_FINGER_PRINT;
	}

	public String getSFTP_USER_ID() {
		return SFTP_USER_ID;
	}

	public void setSFTP_USER_ID(String sFTP_USER_ID) {
		SFTP_USER_ID = sFTP_USER_ID;
	}

	public String getSFTP_PASSWORD() {
		return SFTP_PASSWORD;
	}

	public void setSFTP_PASSWORD(String sFTP_PASSWORD) {
		SFTP_PASSWORD = sFTP_PASSWORD;
	}

	public String getPTRU_AGENT_IP() {
		return PTRU_AGENT_IP;
	}

	public void setPTRU_AGENT_IP(String pTRU_AGENT_IP) {
		PTRU_AGENT_IP = pTRU_AGENT_IP;
	}

	public String getCHANNEL_ENCRYPT_FLAG() {
		return CHANNEL_ENCRYPT_FLAG;
	}

	public void setCHANNEL_ENCRYPT_FLAG(String cHANNEL_ENCRYPT_FLAG) {
		CHANNEL_ENCRYPT_FLAG = cHANNEL_ENCRYPT_FLAG;
	}

	public String getPTRU_AGENT_FLAG() {
		return PTRU_AGENT_FLAG;
	}

	public void setPTRU_AGENT_FLAG(String pTRU_AGENT_FLAG) {
		PTRU_AGENT_FLAG = pTRU_AGENT_FLAG;
	}

	public Integer getPTRU_AGENT_PORT() {
		return PTRU_AGENT_PORT;
	}

	public void setPTRU_AGENT_PORT(Integer pTRU_AGENT_PORT) {
		PTRU_AGENT_PORT = pTRU_AGENT_PORT;
	}

	public String getSFTP_KEY() {
		return SFTP_KEY;
	}

	public void setSFTP_KEY(String sFTP_KEY) {
		SFTP_KEY = sFTP_KEY;
	}

	public String getWEB_AGENT_FLAG() {
		return WEB_AGENT_FLAG;
	}

	public void setWEB_AGENT_FLAG(String wEB_AGENT_FLAG) {
		WEB_AGENT_FLAG = wEB_AGENT_FLAG;
	}

	public String getENCRYPT_AT_REST_FLAG() {
		return ENCRYPT_AT_REST_FLAG;
	}

	public void setENCRYPT_AT_REST_FLAG(String eNCRYPT_AT_REST_FLAG) {
		ENCRYPT_AT_REST_FLAG = eNCRYPT_AT_REST_FLAG;
	}

	public String getENC_AT_REST_PUBLIC_KEY() {
		return ENC_AT_REST_PUBLIC_KEY;
	}

	public void setENC_AT_REST_PUBLIC_KEY(String eNC_AT_REST_PUBLIC_KEY) {
		ENC_AT_REST_PUBLIC_KEY = eNC_AT_REST_PUBLIC_KEY;
	}

	public String getCC_EMAIL_ID() {
		return CC_EMAIL_ID;
	}

	public void setCC_EMAIL_ID(String cC_EMAIL_ID) {
		CC_EMAIL_ID = cC_EMAIL_ID;
	}

	public String getFQDN_NAME() {
		return FQDN_NAME;
	}

	public void setFQDN_NAME(String fQDN_NAME) {
		FQDN_NAME = fQDN_NAME;
	}

	public String getLICENSED_KEY() {
		return LICENSED_KEY;
	}

	public void setLICENSED_KEY(String lICENSED_KEY) {
		LICENSED_KEY = lICENSED_KEY;
	}

	public String getAGENT_TYPE_FLAG() {
		return AGENT_TYPE_FLAG;
	}

	public void setAGENT_TYPE_FLAG(String aGENT_TYPE_FLAG) {
		AGENT_TYPE_FLAG = aGENT_TYPE_FLAG;
	}

	public String getDMZ_FQDN() {
		return DMZ_FQDN;
	}

	public void setDMZ_FQDN(String dMZ_FQDN) {
		DMZ_FQDN = dMZ_FQDN;
	}

}
