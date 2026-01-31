package com.credentek.fantailpm.service;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.pojo.ProcessAlertRequest;

@Service
@Scope("prototype")
public class EmailAlertService {

	final Logger log = LogManager.getLogger(EmailAlertService.class);

	@PersistenceContext
	private EntityManager entityManager;

	@SuppressWarnings("unchecked")
	public List<ProcessAlertRequest> GetEmailForProcessing() {

		log.info("Inside GetEmailForProcessing method of EmailAlertService class");

		String sql = "";
		List<ProcessAlertRequest> p_emailReqList = new ArrayList<ProcessAlertRequest>();
		Session session = null;
		Query query = null;
		List<Object[]> list = null;
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT ALERT_ID, BANK_ID, APPLICATION_ID, EVENT_ID, EVENT_RAISED_TIME, ALERT_RAISED_TIME, ALERT_PROCESSING_TIME_SMS, ALERT_STATUS_SMS, ALERT_PROCESSING_TIME_EMAIL, ALERT_STATUS_EMAIL, MACHINE_ID, ALERT_DATA, REMARKS, DECRYPT_ALERT_FLAG  FROM COM_PROCESS_ALERT_DTL WHERE ALERT_STATUS_EMAIL = 'I'";
			query = session.createQuery(sql);
			list = query.getResultList();
			log.info("Total list count : " + list.size());
			for (Object[] column : list) {

				ProcessAlertRequest alertReq = new ProcessAlertRequest();

				alertReq.m_alertID = Integer.parseInt(String.valueOf(column[0]));// AlertID
				alertReq.m_bankID = Utils.safeString(String.valueOf(column[1]));// BANKID
				alertReq.m_applicationID = Utils.safeLong(column[2]);// APPLICATION_ID
				alertReq.m_eventID = Utils.safeString(String.valueOf(column[3]));// EVENT_ID
				alertReq.m_eventRaisedTime = (Date) column[4];// EVENT_RAISED_TIME
				alertReq.m_alertRaisedTime = (Date) column[5];// ALERT_RAISED_TIME
				alertReq.m_alertProcessingTimeSms = (Date) column[6]; // m_alertProcessingTimeSms
				alertReq.m_alertStatusSms = Utils.safeString(String.valueOf(column[7]));// m_alertStatusSms
				alertReq.m_alertProcessingTimeEmail = (Date) column[8];// m_alertProcessingTimeEmail
				alertReq.m_alertStatusEmail = Utils.safeString(String.valueOf(column[9]));// m_alertStatusSms
				alertReq.m_machineID = Utils.safeString(String.valueOf(column[10])); // MACHINE_ID
				alertReq.m_alertData = Utils.safeString(String.valueOf(column[11])); // ALERT_ID
				alertReq.m_remarks = Utils.safeString(String.valueOf(column[12])); // EVENT_ID
				alertReq.m_decMailFlg = Utils.safeString(String.valueOf(column[13]));// DECRYPT_ALERT_FLAG

				p_emailReqList.add(alertReq);
			}
		} catch (Exception e) {
			log.error(e);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error(ex);
			}
		}
		return p_emailReqList;
	}

	public ProcessAlertRequest getAlertIdRecord(long alert_Id) {

		String sql = "";
		Session session = null;
		Query query = null;
		ProcessAlertRequest processObj = new ProcessAlertRequest();
		List<Object[]> processObjList = new ArrayList<Object[]>();
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT BANK_ID, APPLICATION_ID, EVENT_ID, EVENT_RAISED_TIME, ALERT_RAISED_TIME, ALERT_PROCESSING_TIME_SMS, ALERT_STATUS_SMS, ALERT_PROCESSING_TIME_EMAIL, "
					+ "ALERT_STATUS_EMAIL, MACHINE_ID, ALERT_DATA, REMARKS, DECRYPT_ALERT_FLAG FROM COM_PROCESS_ALERT_DTL WHERE ALERT_ID = :alert_id";
			query = session.createQuery(sql);
			query.setParameter("alert_id", alert_Id);
			log.info("Parameter alert_id: {}", alert_Id);
			processObjList = query.getResultList();
			for (Object[] obj : processObjList) {
				processObj.setM_bankID(Utils.safeString(String.valueOf(obj[0])));
				processObj.setM_applicationID(Utils.safeLong(obj[1]));
				processObj.setM_eventID(Utils.safeString(String.valueOf(obj[2])));
				processObj.setM_eventRaisedTime((Date) obj[3]);
				processObj.setM_alertRaisedTime((Date) obj[4]);
				processObj.setM_alertProcessingTimeSms((Date) obj[5]);
				processObj.setM_alertStatusSms(Utils.safeString(String.valueOf(obj[6])));
				processObj.setM_alertProcessingTimeEmail((Date) obj[7]);
				processObj.setM_alertStatusEmail(Utils.safeString(String.valueOf(obj[8])));
				processObj.setM_machineID(Utils.safeString(String.valueOf(obj[9])));
				processObj.setM_alertData(Utils.safeString(String.valueOf(obj[10])));
				processObj.setM_remarks(Utils.safeString(String.valueOf(obj[11])));
				processObj.setM_decMailFlg(Utils.safeString(String.valueOf(obj[12])));
			}

		} catch (Exception e) {
			log.error(e);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error(ex);
			}
		}
		return processObj;
	}

}
