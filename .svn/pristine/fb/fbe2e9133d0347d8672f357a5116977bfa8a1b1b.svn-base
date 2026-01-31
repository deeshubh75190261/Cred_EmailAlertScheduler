package com.credentek.fantailpm.manager;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import javax.mail.Message;
import javax.mail.MessagingException;
import javax.mail.PasswordAuthentication;
import javax.mail.Transport;
import javax.mail.internet.InternetAddress;
import javax.mail.internet.MimeMessage;
import javax.mail.internet.MimeMessage.RecipientType;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.core.env.Environment;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Component;

import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.core.Constants;
import com.credentek.fantailpm.core.OrchestratorBase;
import com.credentek.fantailpm.core.Status;
import com.credentek.fantailpm.hibernate.pojo.COM_ALERT_TEMPLATE_MST;
import com.credentek.fantailpm.hibernate.pojo.FTP_THREAD_AUDIT_TRAIL;
import com.credentek.fantailpm.pojo.AddressBook;
import com.credentek.fantailpm.pojo.AlertRequest;
import com.credentek.fantailpm.pojo.FtpServiceRequest;
import com.credentek.fantailpm.pojo.ProcessAlertRequest;
import com.credentek.fantailpm.repository.EmailSenderThreadAuditTrailRepository;
import com.credentek.fantailpm.service.EmailAlertService;

@Component
@Scope("prototype")
public class ManagerOrchestrator extends OrchestratorBase {

	String[] recordArray = null;
	Map<String, String> genParamMap = new HashMap<String, String>();
	public boolean g_debug;

	@Autowired
	private ComGenParamMst comGenParamMst;

	@Autowired
	FtpServiceRequest m_serviceRequest;

	@Autowired
	ComAlertTemplateMst m_comAlertTemplateMst;

	@Autowired
	ManagerOracleWriter m_dbWriter;

	@Autowired
	private EmailAlertService emailAlertService;

	@Autowired
	private Environment environment;

	@Autowired
	private EmailSenderThreadAuditTrailRepository emailSenderThreadAuditTrailRepository;

	public long m_threadID;

	@Autowired
	public ManagerOrchestrator(ComGenParamMst comGenParamMst) {
		this.comGenParamMst = comGenParamMst;
		genParamMap = comGenParamMst.GetParameterValue();
	}

	SimpleDateFormat sdf1 = new SimpleDateFormat("dd-MMM-yyyy hh:mm aa");

	final Logger log = LogManager.getLogger("ManagerOrchestrator");

	@PersistenceContext
	private EntityManager entityManager;

	String m_recvData = "";
	String m_smtpEmailId = genParamMap.get("SMTP_SENDER_EMAIL_ID"); // fetching sender email-id_ID
	String m_smtpUserId = m_smtpEmailId;// Changed by Parveen as suggested by Ashutosh sir Both Parameter are having
										// same Value
	String m_smtpPassword = genParamMap.get("SMTP_PASSWORD"); // fetching sender pass
	String m_smtpHost = genParamMap.get("SMTP_HOST"); // fetching sender pass
	String m_smtpPort = genParamMap.get("SMTP_PORT"); // fetching sender pass
	String m_smtpTLSEnabled = genParamMap.get("SMTP_TLS_ENABLED");
	String m_smtpAuth = genParamMap.get("SMTP_AUTH"); // fetching sender pass

	String m_pushApiKey = genParamMap.get("PUSH_API_KEY"); // to check api key for mobile integration
	String m_senderEmailName = genParamMap.get("SENDER_EMAIL_NAME");

	public Status PersistAlertStatusLog(long l_alertID, String p_userID, String l_alertMedium, String p_mobileNOStr,
			String p_deliveryStatus, String p_alertRaisedTime, String p_alertProcessingTimeSms, String p_remarks) {
		m_status.SetStatus(Constants.SUCCESS, " ");
		if ("".equals(p_userID)) {
			p_userID = "FANTAILP";
		}
		try {
			m_status = m_dbWriter.PersistAlertLog(l_alertID, p_userID, l_alertMedium, p_mobileNOStr, p_deliveryStatus,
					p_alertRaisedTime, p_alertProcessingTimeSms, p_remarks);
			if (m_status.GetCode() != Constants.SUCCESS) {
				m_msg = String.format("TID[%d] : Error in PersistAlertLog", m_threadID);
				log.error(m_msg);
				m_status.SetStatus(Constants.GALLOP_ERROR, "Error in PersistAlertLog");
				return m_status;
			} else if ("E".equals(l_alertMedium)) {
				m_status = m_dbWriter.UpdateEmailAlertStatus(l_alertID, p_deliveryStatus);
				if (m_status.GetCode() != Constants.SUCCESS) {
					m_msg = String.format("TID[%d] F510: Error in UpdateEmailAlertStatus", m_threadID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in UpdateEmailAlertStatus");
					return m_status;
				}
			}
			if ("E".equals(p_deliveryStatus)) {
				m_msg = String.format("TID[" + m_threadID + "]: Remarks :: %s", p_remarks);
				log.error(m_msg);
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		return m_status;
	}

	public String GetOverAllBytesWithStatus(String p_statResponse, long p_overAllXmitBytes, String p_status) {
		String l_result = "";
		try {
			int l_statRecLen = p_statResponse.length();
			if (l_statRecLen > 50 && !p_statResponse.contains("ERROR")) {
				recordArray = p_statResponse.split(",");

				p_status = recordArray[4];
				p_overAllXmitBytes = Long.parseLong(recordArray[13]);
				l_result = p_overAllXmitBytes + "~" + p_status;
			} else {
				log.info("TID[" + m_threadID + "]: p_statResponse is not As Per Expected");
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		return l_result;
	}

	@Async("threadPoolTaskExecutor")
	public Status F510(long p_queue) // Email gateway integration
	{

		// -----------------------Thread Audit start--------------------------

		String m_threadName = Thread.currentThread().getName();
		m_threadID = Thread.currentThread().getId();

		FTP_THREAD_AUDIT_TRAIL entity = new FTP_THREAD_AUDIT_TRAIL();

		entity.setRequestId(String.valueOf(p_queue) + "");
		entity.setThreadId(m_threadID);
		entity.setThreadName(m_threadName);
		entity.setStartTime(new Date());
		entity.setServiceName(Constants.EMAILALERT);

		// -----------------------Thread Audit End--------------------------

		String l_bankID = "";
		String l_eventID = "";
		String l_alertRaisedTime = "";
		String l_alertProcessingTimeEmail = "";
		String l_emailTemplateText = "";
		String l_emailSubjectText = "";
		String l_alertData = "";
		String l_remarks = "";
		char l_doNotSendEmail = '\0';
		String l_exceptionDesc = "";
		String l_agentID = "";
		String l_managerID = "";
		String l_deliveryAdd = "";
		String l_tempStr = "";
		long l_alertID = 0;
		String l_requestID = "";
		String l_module = "";
		String l_functionCode = "";
		String l_tagData[] = new String[30];
		String l_userIDList[] = null;
		String strFileNames = "";
		boolean l_recFound = false;

		AddressBook l_addressBookObj = null;
		ArrayList<AddressBook> l_addressBookList = new ArrayList<AddressBook>();
		AlertRequest l_ftpAgentMst = new AlertRequest();

		l_module = "FANTAILP";

		try {

			// recordArray = p_queue.m_record.split(",");
			l_alertID = p_queue;

			ProcessAlertRequest processObj = emailAlertService.getAlertIdRecord(l_alertID);

			try {
				// l_alertID = Long.parseLong(recordArray[0]);
				l_bankID = processObj.getM_bankID();
				l_eventID = processObj.getM_eventID();

				Date alertRaisedTime = processObj.getM_alertRaisedTime();
				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				String formattedDate = dateFormat.format(alertRaisedTime);
				l_alertRaisedTime = formattedDate;

				Date alertProcessingTimeEmail = processObj.getM_alertProcessingTimeEmail();
				String formattedTime = dateFormat.format(alertProcessingTimeEmail);

				l_alertProcessingTimeEmail = formattedTime;
				l_alertData = processObj.getM_alertData();
				l_remarks = processObj.getM_remarks();
				Status m_status = new Status();
				m_status.SetStatus(Constants.SUCCESS, "");
			} catch (Exception e) {
				log.error("Exception:", e);

			}

			// Entry Criteria to proceed further in this function that only mention exp code
			// will processed
			if (l_eventID.compareTo("EXP-100") == 0 || l_eventID.contains("EXP-2")
					|| l_eventID.compareTo("EXP-300") == 0 || l_eventID.contains("EXP-40")
					|| l_eventID.compareTo("EXP-500") == 0 || l_eventID.compareTo("EXP-600") == 0
					|| l_eventID.compareTo("EXP-601") == 0 || l_eventID.compareTo("EXP-700") == 0
					|| l_eventID.compareTo("EXP-702") == 0 || l_eventID.compareTo("EXP-801") == 0
					|| l_eventID.compareTo("EXP-802") == 0) {
				// continue;
				l_exceptionDesc = l_remarks;
			} else {
				m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetEmailAlertRequest");
				m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
				// ResetEmailArray(l_alertID);
				return m_status;
			}

			m_msg = String.format("TID[%d] F510: Processing Alert Id=%d for Event=%s", m_threadID, l_alertID,
					l_eventID);
			log.info(m_msg);

			// Check for valid request ID
			if (l_eventID.compareTo("EXP-100") == 0 || l_eventID.contains("EXP-2")
					|| l_eventID.compareTo("EXP-300") == 0 || l_eventID.contains("EXP-40")) {
				// l_requestID = Long.parseLong(String.valueOf(l_alertData));
				l_requestID = l_alertData;
				// m_status = m_dbWriter.GetSmsAlertRequest(m_serviceRequest, l_requestID);
				Status m_status = new Status();
				m_status.SetStatus(Constants.SUCCESS, "");
				m_msg = String.format("TID[%d] F510: Request Id=%s,Bank Id=%s", m_threadID, l_requestID, l_bankID);
				log.info(m_msg);
				if (m_status.GetCode() != Constants.SUCCESS) {
					m_msg = String.format("TID[%d] F510: Error in GetEmailAlertRequest", m_threadID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetEmailAlertRequest");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
					// ResetEmailArray(l_alertID);
					return m_status;
				}

				if (l_eventID.compareTo("EXP-100") == 0 && ("Y".equals(m_serviceRequest.m_resourceChkFailAlert))) {
					l_userIDList = m_serviceRequest.m_resourceFailAlertTo.split(",");
				} else if (l_eventID.contains("EXP-2") && ("Y".equals(m_serviceRequest.m_fileTransferFailAlert))) {
					l_userIDList = m_serviceRequest.m_fileTrfFailAlertTo.split(",");
				} else if (l_eventID.compareTo("EXP-300") == 0
						&& ("Y".equals(m_serviceRequest.m_transferTimeOutAlert))) {
					l_userIDList = m_serviceRequest.m_transferTimeOutAlertTo.split(",");
				} else if (l_eventID.contains("EXP-40") && ("Y".equals(m_serviceRequest.m_fileTransferSuccessAlert))
						&& "I".equals(m_serviceRequest.m_transferOption)) {
					l_userIDList = m_serviceRequest.m_fileTrfSuccessAlertTo.split(",");
				} else if (l_eventID.contains("EXP-40") && ("Y".equals(m_serviceRequest.m_fileTransferSuccessAlert))
						&& "S".equals(m_serviceRequest.m_transferOption)) {
					l_userIDList = m_serviceRequest.m_fileTrfSuccessAlertTo.split(",");
				} else if (l_eventID.contains("EXP-40") && ("Y".equals(m_serviceRequest.m_fileTransferSuccessAlert))
						&& "A".equals(m_serviceRequest.m_transferOption)) {
					l_userIDList = m_serviceRequest.m_fileTrfSuccessAlertTo.split(",");
				} else {
					m_msg = String.format("TID[%d] F510: Invalid alert scenario for request ID = %s, eventID = %s",
							m_threadID, l_requestID, l_eventID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetEmailAlertRequest");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
					// ResetEmailArray(l_alertID);
					return m_status;
				}

				// Handle rare scenario where transfer fail alert is yes but corresponding user
				// list is empty
				if (l_userIDList.length == 1 && "".equals(l_userIDList[0])) {
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in UserList");
					// ResetEmailArray(l_alertID);
					return m_status;
				}

				for (int iCnt = 0; iCnt < l_userIDList.length; iCnt++) {
					m_status = m_dbWriter.GetAddressBook(l_addressBookList, l_userIDList[iCnt], l_bankID);
				}
				// Added by Ashutosh on 28-Jul-21 against Bug ID.
				if (l_addressBookList.size() == 0) {
					m_msg = String.format("TID[%d] F510: Error in GetAddressBook for request ID = %s, eventID = %s",
							m_threadID, l_requestID, l_eventID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetAddressBook");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
					// ResetEmailArray(l_alertID);
					return m_status;
				}
				for (AddressBook addressObj : l_addressBookList) {
					if (addressObj.m_emailID == null && addressObj.m_emailID_CC == null) {
						m_msg = String.format("TID[%d] F510: Error in GetAddressBook for request ID = %s, eventID = %s",
								m_threadID, l_requestID, l_eventID);
						log.error(m_msg);
						m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetAddressBook");
						m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
						// ResetEmailArray(l_alertID);
						return m_status;
					}
				}
			}

			// step 2: Fetch records from FTP_Service_request table and check the conditions
			// for the alert i.e. which type of alert it is.
			else if (l_eventID.compareTo("EXP-500") == 0 || l_eventID.compareTo("EXP-600") == 0
					|| l_eventID.compareTo("EXP-601") == 0 || l_eventID.compareTo("EXP-801") == 0
					|| l_eventID.compareTo("EXP-802") == 0) {
				l_addressBookObj = new AddressBook();
				l_agentID = l_alertData;
				m_status = m_dbWriter.GetOwnerUserID(l_ftpAgentMst, l_agentID);
				if (m_status.GetCode() != Constants.SUCCESS) {
					m_msg = String.format("TID[%d] F510: Error in GetOwnerUserID", m_threadID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetOwnerUserID");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
					// ResetEmailArray(l_alertID);
					return m_status;
				}
				l_exceptionDesc = l_remarks;

				l_addressBookObj.m_emailID = l_ftpAgentMst.m_emailID;
				l_addressBookObj.m_emailID_CC = l_ftpAgentMst.m_emailID_CC;
				l_addressBookObj.m_userName = l_ftpAgentMst.m_userName;
				l_addressBookObj.m_mobileNO = l_ftpAgentMst.m_mobileNo;
				l_addressBookObj.m_userID = l_ftpAgentMst.m_sendAlertTo;
				l_addressBookList.add(l_addressBookObj);

				if (l_eventID.compareTo("EXP-500") == 0) {
					l_functionCode = "AR";
				} else if (l_eventID.compareTo("EXP-600") == 0) {
					l_functionCode = "AS";
				} else if (l_eventID.compareTo("EXP-601") == 0 || l_eventID.compareTo("EXP-801") == 0
						|| l_eventID.compareTo("EXP-802") == 0) {
					l_functionCode = "LK";
				}

			} else if (l_eventID.compareTo("EXP-700") == 0) {
				l_addressBookObj = new AddressBook();
				l_managerID = l_alertData;
				m_status = m_dbWriter.GetManagerOwnerUserID(l_ftpAgentMst, l_managerID); // Diffrence
				if (m_status.GetCode() != Constants.SUCCESS) {
					m_msg = String.format("TID[%d] F510: Error in GetOwnerUserID", m_threadID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetOwnerUserID");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
					// ResetEmailArray(l_alertID);
					return m_status;
				}
				l_exceptionDesc = l_remarks;
				l_addressBookObj.m_emailID = l_ftpAgentMst.m_emailID;
				l_addressBookObj.m_emailID_CC = l_ftpAgentMst.m_emailID_CC;
				l_addressBookObj.m_userName = l_ftpAgentMst.m_userName;
				l_addressBookObj.m_mobileNO = l_ftpAgentMst.m_mobileNo;
				l_addressBookObj.m_userID = l_ftpAgentMst.m_sendAlertTo;
				l_functionCode = "MR";
				l_addressBookList.add(l_addressBookObj);

			} else if (l_eventID.compareTo("EXP-702") == 0) {
				l_addressBookObj = new AddressBook();
				l_managerID = l_alertData;
				m_status = m_dbWriter.GetManagerOwnerUserID(l_ftpAgentMst, l_managerID); // Diffrence
				if (m_status.GetCode() != Constants.SUCCESS) {
					m_msg = String.format("TID[%d] F510: Error in GetOwnerUserID", m_threadID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in GetOwnerUserID");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
					// ResetEmailArray(l_alertID);
					return m_status;
				}
				l_exceptionDesc = l_remarks;
				l_addressBookObj.m_emailID = l_ftpAgentMst.m_emailID;
				l_addressBookObj.m_emailID_CC = l_ftpAgentMst.m_emailID_CC;
				l_addressBookObj.m_userName = l_ftpAgentMst.m_userName;
				l_addressBookObj.m_mobileNO = l_ftpAgentMst.m_mobileNo;
				l_addressBookObj.m_userID = l_ftpAgentMst.m_sendAlertTo;
				l_functionCode = "LK";
				l_addressBookList.add(l_addressBookObj);

			} else {
				m_msg = String.format("TID[%d] F510: Invalid scenario for request ID = %s, eventID = %s", m_threadID,
						l_requestID, l_eventID);
				log.error(m_msg);
				m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in Email Sending");
				m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Akash on 26 Apr 2013
				// ResetEmailArray(l_alertID);
				m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in Email Sending");
				return m_status;
			}
			////////////////////////////////////////////////////////////////////////////////////////////////////////////////////

			// This below source is temporarily commented as we may use this in the second
			// version of FanTailP, when we will use remote ssmtp authorisation client to
			// send the mail.
			if (l_eventID.compareTo("EXP-500") == 0 || l_eventID.compareTo("EXP-600") == 0
					|| l_eventID.compareTo("EXP-601") == 0 || l_eventID.compareTo("EXP-700") == 0
					|| l_eventID.compareTo("EXP-702") == 0 || l_eventID.compareTo("EXP-801") == 0
					|| l_eventID.compareTo("EXP-802") == 0) {
				COM_ALERT_TEMPLATE_MST com_alert_temp_mst = new COM_ALERT_TEMPLATE_MST();

				l_recFound = m_comAlertTemplateMst.GetEmailTemplateText(l_bankID, l_module, l_functionCode, l_eventID,
						com_alert_temp_mst);
				if (l_recFound) {

					l_doNotSendEmail = com_alert_temp_mst.getDO_NOT_SEND_EMAIL().charAt(0);
					l_emailTemplateText = com_alert_temp_mst.getEMAIL_TEMPLATE_TEXT();
					l_emailSubjectText = com_alert_temp_mst.getEMAIL_SUBJECT_TEXT();
				}
				if ((l_recFound == true) && (l_doNotSendEmail == 'N')) {

					l_tagData[1] = l_alertData;

					l_tagData[2] = String.format("%d", m_serviceRequest.m_instrID);

					l_tagData[3] = m_serviceRequest.m_sourceIPAddress;

					l_tagData[4] = m_serviceRequest.m_sourceMachineName;

					l_tagData[5] = m_serviceRequest.m_sourceFolder;

					l_tagData[6] = m_serviceRequest.m_destIPAddress;

					l_tagData[7] = m_serviceRequest.m_destMachineName;

					l_tagData[8] = m_serviceRequest.m_destFolder;

					l_tagData[9] = m_serviceRequest.m_fileOptionValue;

					l_tagData[10] = m_serviceRequest.m_sourceFileName;

					l_tagData[11] = l_addressBookList.get(0).m_userName;

					l_tagData[12] = l_ftpAgentMst.m_machineName;

					l_tagData[13] = l_exceptionDesc;

					if (!"".equals(m_serviceRequest.m_executionDateTime)
							&& m_serviceRequest.m_executionDateTime != null) {
						Date tempDate = Utils.getDateFromString("yyyy-MM-dd hh:mm:ss",
								m_serviceRequest.m_executionDateTime);
						m_serviceRequest.m_executionDateTime = sdf1.format(tempDate);
					}
					l_tagData[14] = m_serviceRequest.m_executionDateTime;

					strFileNames = m_serviceRequest.m_fileNameStr;

					if (!"".equals(strFileNames) && strFileNames != null) {

						if (strFileNames.length() > 500) {
							strFileNames = strFileNames.substring(0, 500);
						}
					}

					l_tagData[15] = strFileNames;

					l_tagData[16] = "" + m_serviceRequest.m_fileCount;

					l_tagData[17] = "" + m_serviceRequest.m_totalFileSize;

					l_tagData[18] = "transferred and decrypted";

					l_tagData[19] = "transferred";
				} else {
					l_deliveryAdd = String.format("%s|%s", l_addressBookList.get(0).m_emailID,
							l_addressBookList.get(0).m_emailID_CC);

					m_status = PersistAlertStatusLog(l_alertID, l_addressBookList.get(0).m_userName, "E", l_deliveryAdd,
							"E", l_alertRaisedTime, l_alertProcessingTimeEmail,
							"EMAIL Template not found in com_alert_template_mst table for EXP-5");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Ashutosh on 13 Mar 2020
					// ResetEmailArray(l_alertID);
					if (m_status.GetCode() != Constants.SUCCESS) {
						m_msg = String.format("TID[%d] F510: Error in PersistAlertStatusLog", m_threadID);
						log.error(m_msg);
						m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in PersistAlertStatusLog");
						return m_status;
					}

					return m_status;
				}
				// Code ended for template based email
			} else if ("I".equals(m_serviceRequest.m_transferOption)) {

				l_functionCode = "QT";

				COM_ALERT_TEMPLATE_MST com_alert_temp_mst2 = new COM_ALERT_TEMPLATE_MST();

				l_recFound = m_comAlertTemplateMst.GetEmailTemplateText(l_bankID, l_module, l_functionCode, l_eventID,
						com_alert_temp_mst2);
				if (l_recFound) {
					l_emailTemplateText = com_alert_temp_mst2.getEMAIL_TEMPLATE_TEXT();
					l_emailSubjectText = com_alert_temp_mst2.getEMAIL_SUBJECT_TEXT();
					l_doNotSendEmail = com_alert_temp_mst2.getDO_NOT_SEND_EMAIL().charAt(0);
				}
				if ((l_recFound == true) && (l_doNotSendEmail == 'N')) {
					l_tagData[1] = l_requestID;
					l_tagData[2] = String.format("%d", m_serviceRequest.m_instrID);
					l_tagData[3] = m_serviceRequest.m_sourceIPAddress;
					l_tagData[4] = m_serviceRequest.m_sourceMachineName;
					l_tagData[5] = m_serviceRequest.m_sourceFolder;
					l_tagData[6] = m_serviceRequest.m_destIPAddress;
					l_tagData[7] = m_serviceRequest.m_destMachineName;
					l_tagData[8] = m_serviceRequest.m_destFolder;
					l_tagData[9] = m_serviceRequest.m_fileOptionValue;
					l_tagData[10] = m_serviceRequest.m_sourceFileName;
					l_tagData[11] = l_addressBookList.get(0).m_userName;
					l_tagData[12] = l_ftpAgentMst.m_machineName;
					l_tagData[13] = l_exceptionDesc;
					if (!"".equals(m_serviceRequest.m_executionDateTime)
							&& m_serviceRequest.m_executionDateTime != null) {
						Date tempDate = Utils.getDateFromString("yyyy-MM-dd hh:mm:ss",
								m_serviceRequest.m_executionDateTime);
						m_serviceRequest.m_executionDateTime = sdf1.format(tempDate);
					}
					l_tagData[14] = m_serviceRequest.m_executionDateTime;

					strFileNames = m_serviceRequest.m_fileNameStr;

					if (!"".equals(strFileNames)) {

						if (strFileNames.length() > 500) {
							strFileNames = strFileNames.substring(0, 500);

						}
						if (strFileNames.endsWith(",")) {
							strFileNames = strFileNames.substring(0, strFileNames.length() - 1);
						}
					}
					l_tagData[15] = strFileNames;

					l_tagData[16] = "" + m_serviceRequest.m_fileCount;

					l_tagData[17] = "" + m_serviceRequest.m_totalFileSize;

					l_tagData[18] = "transferred and decrypted";

					l_tagData[19] = "transferred";
				} else {

					m_msg = String.format("TID[%d]: alertId = %d, UserId = %s, EmailId = %s|%s", m_threadID, l_alertID,
							l_addressBookList.get(0).m_userName, l_addressBookList.get(0).m_emailID,
							l_addressBookList.get(0).m_emailID_CC);
					log.info(m_msg);

					m_status = PersistAlertStatusLog(l_alertID, "FANTAILP", "E", "FANTAILP", "E", l_alertRaisedTime,
							l_alertProcessingTimeEmail,
							"EMAIL Template not found in com_alert_template_mst table for quick file transfer");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Ashutosh on 13 Mar 2020
					// ResetEmailArray(l_alertID);
					if (m_status.GetCode() != Constants.SUCCESS) {
						m_msg = String.format("TID[%d] F510: Error in PersistAlertStatusLog", m_threadID);
						log.error(m_msg);
						m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in PersistAlertStatusLog");
						return m_status;
					}

					m_status.SetStatus(Constants.GALLOP_ERROR, "GetEMAILTemplateInfo");
					return m_status;
				}
			} else if ("S".equals(m_serviceRequest.m_transferOption) || "A".equals(m_serviceRequest.m_transferOption)) {

				l_functionCode = "ST";

				COM_ALERT_TEMPLATE_MST com_alert_temp_mst3 = new COM_ALERT_TEMPLATE_MST();

				l_recFound = m_comAlertTemplateMst.GetEmailTemplateText(l_bankID, l_module, l_functionCode, l_eventID,
						com_alert_temp_mst3);
				if (l_recFound) {
					l_doNotSendEmail = com_alert_temp_mst3.getDO_NOT_SEND_EMAIL().charAt(0);
					l_emailTemplateText = com_alert_temp_mst3.getEMAIL_TEMPLATE_TEXT();
					l_emailSubjectText = com_alert_temp_mst3.getEMAIL_SUBJECT_TEXT();
				}

				if ((l_recFound == true) && (l_doNotSendEmail == 'N')) {

					l_tagData[1] = String.format("%d", l_requestID);
					l_tagData[2] = String.format("%d", m_serviceRequest.m_instrID);
					l_tagData[3] = m_serviceRequest.m_sourceIPAddress;
					l_tagData[4] = m_serviceRequest.m_sourceMachineName;
					l_tagData[5] = m_serviceRequest.m_sourceFolder;
					l_tagData[6] = m_serviceRequest.m_destIPAddress;
					l_tagData[7] = m_serviceRequest.m_destMachineName;
					l_tagData[8] = m_serviceRequest.m_destFolder;
					l_tagData[9] = m_serviceRequest.m_fileOptionValue;
					l_tagData[10] = m_serviceRequest.m_sourceFileName;
					// l_tagData[11] = l_addressBook.m_userName;
					l_tagData[12] = l_ftpAgentMst.m_machineName;
					l_tagData[13] = l_exceptionDesc;
					if (!"".equals(m_serviceRequest.m_executionDateTime)
							&& m_serviceRequest.m_executionDateTime != null) {
						Date tempDate = Utils.getDateFromString("yyyy-MM-dd hh:mm:ss",
								m_serviceRequest.m_executionDateTime);
						m_serviceRequest.m_executionDateTime = sdf1.format(tempDate);
					}
					l_tagData[14] = m_serviceRequest.m_executionDateTime;

					strFileNames = m_serviceRequest.m_fileNameStr;

					if (!"".equals(strFileNames)) {

						if (strFileNames.length() > 500) {
							strFileNames = strFileNames.substring(0, 500);

						}
						if (strFileNames.endsWith(",")) {
							strFileNames = strFileNames.substring(0, strFileNames.length() - 1);
						}
					}
					l_tagData[15] = strFileNames;

					l_tagData[16] = "" + m_serviceRequest.m_fileCount;

					l_tagData[17] = "" + m_serviceRequest.m_totalFileSize;

					l_tagData[18] = "transferred and decrypted";

					l_tagData[19] = "transferred";
				} else {

					m_status = PersistAlertStatusLog(l_alertID, "FANTAILP", "E", "FANTAILP", "E", l_alertRaisedTime,
							l_alertProcessingTimeEmail,
							"EMAIL Template not found in com_alert_template_mst table for scheduled file transfer case");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Ashutosh on 13 Mar 2020
					// ResetEmailArray(l_alertID);
					if (m_status.GetCode() != Constants.SUCCESS) {
						m_msg = String.format("TID[%d] F510: Error in PersistAlertStatusLog", m_threadID);
						log.error(m_msg);
						m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in PersistAlertStatusLog");
						return m_status;
					}

					m_status.SetStatus(Constants.GALLOP_ERROR, "GetEMAILTemplateInfo");
					return m_status;
				}
			} else {
				m_status = PersistAlertStatusLog(l_alertID, "FANTAILP", "E", "FANTAILP", "E", l_alertRaisedTime,
						l_alertProcessingTimeEmail, "Not an valid record for Email");
				m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Ashutosh on 13 Mar 2020
				// ResetEmailArray(l_alertID);
				if (m_status.GetCode() != Constants.SUCCESS) {
					m_msg = String.format("TID[%d] F510: Error in PersistAlertStatusLog", m_threadID);
					log.error(m_msg);
					m_status.SetStatus(Constants.GALLOP_ERROR, "F510: Error in PersistAlertStatusLog");
					return m_status;
				}

				return m_status;
			}

			/// Email Sending Part
			m_msg = String.format("TID[%d]: Going to send Email", m_threadID);
			log.info(m_msg);

			String l_tagName = "";
			for (int i = 1; i < 30; i++) {
				if (l_tagData[i] != null && l_tagData[i].length() > 0 && i != 11) {
					l_tagName = "<TAG" + i + ">";
					l_emailSubjectText = l_emailSubjectText.replaceAll(l_tagName,
							java.util.regex.Matcher.quoteReplacement(l_tagData[i]));

					l_emailTemplateText = l_emailTemplateText.replaceAll(l_tagName,
							java.util.regex.Matcher.quoteReplacement(l_tagData[i]));
				}
			}

			for (AddressBook addressObj : l_addressBookList) {
				l_tempStr = "";
				l_tagName = "<TAG11>";
				String l_emailTemplateTextTemp = l_emailTemplateText;
				if (l_emailTemplateTextTemp.contains(l_tagName)) {
					l_emailTemplateTextTemp = l_emailTemplateText.replaceAll(l_tagName,
							java.util.regex.Matcher.quoteReplacement(addressObj.m_userName));
				}
				l_tempStr = sendEmail_Manager(addressObj.m_emailID, addressObj.m_emailID_CC, l_emailSubjectText,
						l_emailTemplateTextTemp, genParamMap.get("SMTP_AUTH"), genParamMap.get("SMTP_TLS_ENABLED"),
						genParamMap.get("SMTP_HOST"), genParamMap.get("SMTP_PORT"));

				if (addressObj.m_userID != null || "".equals(addressObj.m_userID)
						|| "null".equals(addressObj.m_userID)) {
					addressObj.m_userID = "FANTAILP";
				}

				if ("ERROR".equals(l_tempStr)) {
					m_msg = String.format("TID[%d]: alertId = %d, UserId = %s, EmailId = %s", m_threadID, l_alertID,
							addressObj.m_userID, addressObj.m_emailID);
					log.info(m_msg);
					l_deliveryAdd = String.format("%s|%s", addressObj.m_emailID, addressObj.m_emailID_CC);

					m_status = PersistAlertStatusLog(l_alertID, addressObj.m_userID, "E", l_deliveryAdd, "E",
							l_alertRaisedTime, l_alertProcessingTimeEmail,
							"Email not sent as sendmail command not executed successfully");
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "E");// Added by Ashutosh on 13 Mar 2020
				} else {
					m_msg = String.format("TID[%d]: alertId = %d, UserId = %s, EmailId = %s", m_threadID, l_alertID,
							addressObj.m_userID, addressObj.m_emailID);
					log.info(m_msg);
					l_deliveryAdd = String.format("%s|%s", addressObj.m_emailID, addressObj.m_emailID_CC);
					m_status = PersistAlertStatusLog(l_alertID, addressObj.m_userID, "E", l_deliveryAdd, "D",
							l_alertRaisedTime, l_alertProcessingTimeEmail, l_emailTemplateText);
					m_dbWriter.UpdateEmailAlertStatus(l_alertID, "D");// Added by Ashutosh on 13 Mar 2020
				}
			}
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception ", e);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable ", e);
		}
		// ResetEmailArray(l_alertID);

		// -----------------------Thread Audit start--------------------------
		entity.setEndTime(new Date());
		emailSenderThreadAuditTrailRepository.save(entity);
		// -----------------------Thread Audit start--------------------------

		return m_status;
	}

	public String sendEmail_Manager(String p_toList, String p_ccList, String p_subjectText, String p_messageText,
			String smtpAuth, String smtpTLSEnabled, String smtpHost, String smtpPort) {
		try {
			if ("".equals(m_smtpEmailId) || "".equals(m_smtpUserId) || "".equals(m_smtpPassword) || "".equals(smtpHost)
					|| "".equals(smtpPort) || "".equals(smtpTLSEnabled) || "".equals(smtpAuth)) {
				log.error("TID[" + m_threadID + "]: Error in fetching Paramater values from database for Send Mail: "
						+ m_smtpEmailId + ", " + m_smtpUserId + ", " + m_smtpPassword + ", " + smtpHost + ", "
						+ smtpPort + ", " + smtpTLSEnabled + ", " + smtpAuth);
				return "ERROR";
			}
			String[] l_ccList = null;
			String[] l_toList = null;
			if (p_toList == null) {
				log.error("TID[" + m_threadID + "]: Error : Invalid To/Cc List");
				return "ERROR";
			}

			if (p_toList != null && p_toList.contains(",")) {
				l_toList = p_toList.split(",");
			} else if (p_toList != null && p_toList.length() > 5) {
				l_toList = new String[1];
				l_toList[0] = p_toList;
			}

			if (p_ccList != null && p_ccList.contains(",")) {
				l_ccList = p_ccList.split(",");
			} else if (p_ccList != null && p_ccList.length() > 5) {
				l_ccList = new String[1];
				l_ccList[0] = p_ccList;
			}

			// Assuming you are sending email through relay.jangosmtp.net
			// String host = "smtp.gmail.com";
			Properties props = new Properties();
			log.info("TID[" + m_threadID + "]:smtpAuth " + smtpAuth + ", smtpTLSEnabled " + smtpTLSEnabled
					+ ", smtpHost " + smtpHost + "& smtpPort " + smtpPort);

			props.put("mail.smtp.auth", smtpAuth.toString());
			props.put("mail.smtp.starttls.enable", smtpTLSEnabled.toString());
			props.put("mail.smtp.host", smtpHost.toString());
			props.put("mail.smtp.port", smtpPort.toString());

			/*
			 * if(!"".equals(m_gd.m_proxyHost) && m_gd.m_proxyPort > 0) {
			 * props.put("mail.smtp.proxy.host",m_gd.m_proxyHost);
			 * props.put("mail.smtp.proxy.port",String.valueOf(m_gd.m_proxyPort)); }
			 */

			// Get the Session object.
			javax.mail.Session session = javax.mail.Session.getInstance(props, new javax.mail.Authenticator() {
				protected PasswordAuthentication getPasswordAuthentication() {
					return new PasswordAuthentication(genParamMap.get("SMTP_SENDER_EMAIL_ID"),
							genParamMap.get("SMTP_PASSWORD"));
				}
			});

			try {
				// Create a default MimeMessage object.
				Message message = new MimeMessage(session);

				// Set From: header field of the header.
				message.setFrom(new InternetAddress("noreply.fantailp@credentek.com"));
				// message.setCC(new InternetAddress(CC));

				if ((!"".equals(genParamMap.get("SENDER_EMAIL_NAME")))
						&& (genParamMap.get("SENDER_EMAIL_NAME") != null)) {
					// Set From: header field of the header.
					message.setFrom(new InternetAddress(genParamMap.get("SENDER_EMAIL_NAME")));
					// message.setCC(new InternetAddress(CC));
				} else {
					message.setFrom(new InternetAddress(genParamMap.get("SMTP_SENDER_EMAIL_ID")));
				}

				if (l_toList != null) {
					for (int i = 0; i < l_toList.length; i++) {
						if (l_toList[i].contains("@") && l_toList[i].contains(".")) {
							message.addRecipient(RecipientType.TO, new InternetAddress(l_toList[i].trim()));
						}
					}
				}

				if (l_ccList != null) {
					for (int i = 0; i < l_ccList.length; i++) {
						if (l_ccList[i].contains("@") && l_ccList[i].contains(".")) {
							message.addRecipient(RecipientType.CC, new InternetAddress(l_ccList[i].trim()));
						}
					}
				}
				// Set Subject: header field
				message.setSubject(p_subjectText);
				// Now set the actual message
				message.setContent(p_messageText, "text/html");
				// Send message
				Transport.send(message);
				log.info("TID[" + m_threadID + "]: Sent message successfully....");
				m_msg = "GALLOP_SUCCESS";
			} catch (MessagingException e) {
				m_msg = "ERROR";
				log.error("TID[" + m_threadID + "]:Error While Sending Email : ", e);
			} catch (Exception e) {
				m_msg = "ERROR";
				log.error("TID[" + m_threadID + "]:Error While Sending Email : ", e);
			}
			return m_msg;
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "]: Exception: ", e);
			return "ERROR";
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "]: Throwable: ", e);
			return "ERROR";
		}
	}

}
