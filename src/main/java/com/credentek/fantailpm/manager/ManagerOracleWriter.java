package com.credentek.fantailpm.manager;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailpm.common.Utils;
import com.credentek.fantailpm.core.Constants;
import com.credentek.fantailpm.core.Status;
import com.credentek.fantailpm.hibernate.pojo.COM_PROCESS_ALERT_LOG;
import com.credentek.fantailpm.pojo.AddressBook;
import com.credentek.fantailpm.pojo.AlertRequest;

@Component
public class ManagerOracleWriter {
	final Logger log = LogManager.getLogger("ManagerOracleWriter");
	
	@Autowired
	Status m_status;

	@PersistenceContext
	private EntityManager entityManager;

	String m_msg;
	int m_threadID;
	long dbAccessTime = new Date().getTime();

	public ManagerOracleWriter() {

	}

	public ManagerOracleWriter(int p_threadID)/* : OracleConnection() */
	{
		log.info("TID[" + m_threadID + "]: inside ManagerOracleWriter class Constructor");
		m_threadID = p_threadID;
	}

	@Transactional
	public Status UpdateEmailAlertStatus(long l_alertID, String p_status) {
		String sql = "";
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);
			//session.getTransaction().begin();
			sql = "UPDATE COM_PROCESS_ALERT_DTL SET ALERT_STATUS_EMAIL = :ALERT_STATUS_EMAIL WHERE ALERT_ID = :ALERT_ID";
			query = session.createQuery(sql);
			query.setParameter("ALERT_STATUS_EMAIL", p_status);
			query.setParameter("ALERT_ID", l_alertID);
			query.executeUpdate();
			//session.getTransaction().commit();
		} catch (HibernateException he) {
			log.error("TID[" + m_threadID + "] : HibernateException : ", he);
			session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID + "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s",
					he.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "] : Exception : ", e);
			//session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s, ",
					e.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
			//session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s, ",
					e.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "] : Exception : ", ex);
				m_msg = String.format(
						"TID[" + m_threadID
								+ "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s",
						ex.getMessage());
				log.error(m_msg);
				m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
			}
		}
		return m_status;
	}

	@Transactional
	public Status PersistAlertLog(long p_alertID, String p_userID, String p_alertMedium, String p_deliveryAddress,
			String p_deliveryStatus, String p_alertCreationTime, String p_alertDeliveryTime, String p_alertText) {
		Session session = null;
		Date tempDate = null;
		try {
			session = entityManager.unwrap(Session.class);
			//session.getTransaction().begin();
			if (p_deliveryAddress.endsWith("\\|")) {
				p_deliveryAddress = p_deliveryAddress.substring(0, p_deliveryAddress.length() - 1);
			}
			long seqNo = 0;
			//seqNo = m_gd.m_sequnce.getSequence("COM_PROCESS_ALERT_LOG_ID");
			COM_PROCESS_ALERT_LOG l_comProceesAlertLog = new COM_PROCESS_ALERT_LOG();
			l_comProceesAlertLog.setALERT_ID(p_alertID);// ALERT_ID
			l_comProceesAlertLog.setUSER_ID(p_userID);// USER ID
			l_comProceesAlertLog.setALERT_MEDIUM(p_alertMedium);// ALERT MEDIUM
			l_comProceesAlertLog.setDELIVERY_ADDRESS(p_deliveryAddress);// DELIVERY_ADRESS
			l_comProceesAlertLog.setDELIVERY_STATUS(p_deliveryStatus); // DELIVERY STATUS
			p_alertCreationTime = p_alertCreationTime.split("\\.")[0];
			tempDate = Utils.toDate("yyyy-MM-dd HH:mm:ss", p_alertCreationTime);
			l_comProceesAlertLog.setALERT_CREATION_TIME(tempDate); // ALERTCREATIONTIME
			p_alertDeliveryTime = p_alertDeliveryTime.split("\\.")[0];
			tempDate = Utils.toDate("yyyy-MM-dd HH:mm:ss", p_alertDeliveryTime);
			l_comProceesAlertLog.setALERT_DELIVERY_TIME(tempDate);// ALERT_DELIVERY_TIME
			l_comProceesAlertLog.setALERT_TEXT(p_alertText);// ALERT_TEXT
			l_comProceesAlertLog.setCC_DELIVERY_ADDRESS("");
			l_comProceesAlertLog.setID(seqNo);
			session.save(l_comProceesAlertLog);
			//session.getTransaction().commit();
			m_status.SetStatus(Constants.SUCCESS, "");
		} catch (HibernateException he) {
			log.error("TID[" + m_threadID + "] HibernateException : ", he);
			//session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Inserting Entries at table COM_PROCESS_ALERT_LOG.  ErrMsg=%s",
					he.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "] Exception : ", e);
			//session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Inserting Entries at table COM_PROCESS_ALERT_LOG.  ErrMsg=%s, ",
					e.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
			//session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Inserting Entries at table COM_PROCESS_ALERT_LOG.  ErrMsg=%s, ",
					e.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "] : Exception : ", ex);
				m_msg = String.format(
						"TID[" + m_threadID
								+ "] : Exception while Inserting Entries at table COM_PROCESS_ALERT_LOG.  ErrMsg=%s",
						ex.getMessage());
				log.error(m_msg);
				m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
			}
		}
		return m_status;
	}

	public Status GetOwnerUserID(AlertRequest p_ftpAgentMst, String p_agentID) {
		log.info("Inside GetOwnerUserID :: p_agentID :: " + p_agentID);
		String sql = "";
		int fieldNo = 0;
		Session session = null;
		Query query = null;
		List<Object[]> list = null;
		m_status.SetStatus(Constants.GALLOP_ERROR, "");
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT SEND_ALERT_TO,MACHINE_NAME, MOBILE_NO, USER_NAME, EMAIL_ID, CC_EMAIL_ID FROM FTP_AGENT_MST WHERE AGENT_ID =:AGENT_ID";
			query = session.createQuery(sql);
			query.setParameter("AGENT_ID", p_agentID);
			list = query.getResultList();
			for (Object[] column : list) {
				fieldNo = 0;
				fieldNo++;
				p_ftpAgentMst.m_sendAlertTo = Utils.safeString(String.valueOf(column[0]));// m_sendAlertTo
				fieldNo++;
				p_ftpAgentMst.m_machineName = Utils.safeString(String.valueOf(column[1]));// Machine_Name
				fieldNo++;
				p_ftpAgentMst.m_mobileNo = Utils.safeString(String.valueOf(column[2]));// mobile_no
				fieldNo++;
				p_ftpAgentMst.m_userName = Utils.safeString(String.valueOf(column[3]));// user_name
				fieldNo++;
				p_ftpAgentMst.m_emailID = Utils.safeString(String.valueOf(column[4]));// email_id
				fieldNo++;
				p_ftpAgentMst.m_emailID_CC = Utils.safeString(String.valueOf(column[5]));// CC_email_id
				m_status.SetStatus(Constants.SUCCESS, "");
			}
		} catch (HibernateException he) {
			log.error("TID[" + m_threadID + "] : HibernateException : ", he);
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Fetching Entries at table FTP_AGENT_MST.  ErrMsg=%s at Line NO : %d",
					he.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "] : Exception : ", e);
			m_msg = String.format("TID[" + m_threadID
					+ "] : Exception while Fetching Entries at table FTP_AGENT_MST.  ErrMsg=%s, at Line NO : %d ",
					e.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
			m_msg = String.format("TID[" + m_threadID
					+ "] : Exception while Fetching Entries at table FTP_AGENT_MST.  ErrMsg=%s, at Line NO : %d ",
					e.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "] : Exception : ", ex);
				m_msg = String.format(
						"TID[" + m_threadID + "] : Exception while Fetching Entries at table FTP_AGENT_MST.  ErrMsg=%s",
						ex.getMessage());
				log.error(m_msg);
				m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
			}
		}
		return m_status;
	}

	public Status UpdateEmailAlertAllStatus() {
		String sql = "";
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);
			session.getTransaction().begin();
			sql = "UPDATE COM_PROCESS_ALERT_DTL SET ALERT_STATUS_EMAIL = 'I' WHERE coalesce(ALERT_STATUS_EMAIL,'S') in ('S','P')";
			query = session.createQuery(sql);
			query.executeUpdate();
			session.getTransaction().commit();
			m_status.SetStatus(Constants.SUCCESS, "");
		} catch (HibernateException he) {
			log.error("TID[" + m_threadID + "] : HibernateException : ", he);
			session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID + "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s",
					he.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "] : Exception : ", e);
			session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s, ",
					e.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
			session.getTransaction().rollback();
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s, ",
					e.getMessage());
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "] : Exception : ", ex);
				m_msg = String.format(
						"TID[" + m_threadID
								+ "] : Exception while Updating Entries at table COM_PROCESS_ALERT.  ErrMsg=%s",
						ex.getMessage());
				log.error(m_msg);
				m_status.SetStatus(Constants.ERROR_COMMITING_TABLE, m_msg);
			}
		}
		return m_status;
	}

	public Status GetManagerOwnerUserID(AlertRequest p_ftpAgentMst, String p_managerID) {
		Session session = null;
		Query query = null;
		List<Object[]> list = null;
		String sql = "";
		int fieldNo = 0;
		m_status.SetStatus(Constants.GALLOP_ERROR, "");
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT SEND_ALERT_TO, MACHINE_NAME, MOBILE_NO, OWNER_NAME, EMAIL_ID FROM COM_MANAGER_HEARTBEAT WHERE MANAGER_ID =:MANAGER_ID";
			query = session.createQuery(sql);
			query.setParameter("MANAGER_ID", p_managerID);
			list = query.getResultList();
			for (Object[] col : list) {
				fieldNo++;
				// m_sendAlertTo
				p_ftpAgentMst.m_sendAlertTo = Utils.safeString(String.valueOf(col[0]));
				fieldNo++;
				// Machine_Name
				p_ftpAgentMst.m_machineName = Utils.safeString(String.valueOf(col[1]));
				fieldNo++;
				// mobile_no
				p_ftpAgentMst.m_mobileNo = Utils.safeString(String.valueOf(col[2]));
				fieldNo++;
				// user_name
				p_ftpAgentMst.m_userName = Utils.safeString(String.valueOf(col[3]));
				fieldNo++;
				// email_id
				p_ftpAgentMst.m_emailID = Utils.safeString(String.valueOf(col[4]));
				m_status.SetStatus(Constants.SUCCESS, "");
			}
		} catch (HibernateException he) {
			log.error("TID[" + m_threadID + "] : HibernateException : ", he);
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Fetching Entries at table FTP_AGENT_MST. ErrMsg=%s, Field No = %d. ",
					he.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "] : Exception : ", e);
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Fetching Entries at table FTP_AGENT_MST. ErrMsg=%s, Field No = %d. ",
					e.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
			m_msg = String.format(
					"TID[" + m_threadID
							+ "] : Exception while Fetching Entries at table FTP_AGENT_MST. ErrMsg=%s, Field No = %d. ",
					e.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "] : Exception : ", ex);
				m_msg = String.format("TID[" + m_threadID
						+ "] : Exception while Fetching Entries at table FTP_AGENT_MST. ErrMsg=%s, Field No = %d. ",
						ex.getMessage(), fieldNo);
				log.error(m_msg);
				m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
			}
			if (fieldNo == 0) {
				m_status.SetStatus(Constants.NO_NEW_WORK_PACKET, "No Request for Processing");
			} else {
				m_status.SetStatus(Constants.SUCCESS, "Request Received Successfully");
			}
		}
		return m_status;
	}

	public String exceptionDesciption(String exceptionCode) {
		String sql = "";
		Session session = null;
		Query query1 = null;
		List listquery1 = null;
		String expDescription = "";
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT EXCEPTION_DESC FROM COM_EXCEPTION_MST WHERE EXCEPTION_CD=:EXCEPTION_CD";
			query1 = session.createQuery(sql);
			query1.setParameter("EXCEPTION_CD", exceptionCode);
			listquery1 = query1.getResultList();
			if (listquery1.size() > 0) {
				expDescription = String.valueOf(listquery1.get(0));
			}
		} catch (HibernateException ex) {
			log.error("TID[" + m_threadID + "] : HibernateException : ", ex);
		} catch (Exception ex) {
			log.error("TID[" + m_threadID + "] : Exception :", ex);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "]: ", ex);
			}
		}
		return expDescription;
	}

	public Status GetAddressBook(ArrayList<AddressBook> p_addressBookList, String p_userID, String p_bankID) {
		log.info("TID[" + m_threadID + "]: Inside GetAddressBook :: p_userID :: " + p_userID + " p_bankID :: "
				+ p_bankID);
		String sql = "", l_emailID = "", l_userName = "";
		int fieldNo = 0;
		Session session = null;
		Query query = null;
		List<Object[]> list = null;
		m_status.SetStatus(Constants.SUCCESS, "");
		if (p_userID != null) {
			p_userID = p_userID.trim();
		}
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT USER_ID, USER_CD, USER_NAME, MOBILE_NO, EMAIL_ID, CC_EMAIL_ID, ORGANISATION, BANK_ID, AUTH_STATUS, ACTIVE_FLAG  FROM COM_ADDRESS_BOOK WHERE USER_ID =:USER_ID AND BANK_ID=:BANK_ID AND ACTIVE_FLAG = 'Y'";
			query = session.createQuery(sql);
			query.setParameter("USER_ID", p_userID);
			query.setParameter("BANK_ID", p_bankID);
			list = query.getResultList();
			for (Object[] column : list) {
				AddressBook l_addressBook = new AddressBook();
				fieldNo++;
				l_addressBook.m_userID = Utils.safeString(String.valueOf(column[0]));// User_ID
				fieldNo++;
				l_addressBook.m_userCD = Utils.safeString(String.valueOf(column[1]));// UserCD
				fieldNo++;
				l_addressBook.m_userName = Utils.safeString(String.valueOf(column[2]));
				fieldNo++;
				l_addressBook.m_mobileNO = Utils.safeString(String.valueOf(column[3]));// MobileNO
				fieldNo++;
				l_addressBook.m_emailID = Utils.safeString(String.valueOf(column[4]));
				fieldNo++;
				l_addressBook.m_emailID_CC = Utils.safeString(String.valueOf(column[5]));
				fieldNo++;
				l_addressBook.m_organisation = Utils.safeString(String.valueOf(column[6]));// m_organisation
				fieldNo++;
				l_addressBook.m_bankID = Utils.safeString(String.valueOf(column[7]));// BANK_ID
				fieldNo++;
				l_addressBook.m_authStatus = Utils.safeString(String.valueOf(column[8]));// m_authStatus
				fieldNo++;
				l_addressBook.m_activeFlag = Utils.safeString(String.valueOf(column[9]));// m_activeFlag
				fieldNo++;
				p_addressBookList.add(l_addressBook);
			}
		} catch (HibernateException he) {
			log.error("TID[" + m_threadID + "] : HibernateException : ", he);
			m_msg = String.format("TID[" + m_threadID
					+ "] : Exception while Fetching Entries at table COM_ADDRESS_BOOK.  ErrMsg=%s at Line in Query=%d",
					he.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} catch (Exception e) {
			log.error("TID[" + m_threadID + "] : Exception : ", e);
			m_msg = String.format("TID[" + m_threadID
					+ "] : Exception while Fetching Entries at table COM_ADDRESS_BOOK.  ErrMsg=%s, at Line in Query=%d ",
					e.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} catch (Throwable e) {
			log.error("TID[" + m_threadID + "] : Throwable: ", e);
			m_msg = String.format("TID[" + m_threadID
					+ "] : Exception while Fetching Entries at table COM_ADDRESS_BOOK.  ErrMsg=%s, at Line in Query=%d ",
					e.getMessage(), fieldNo);
			log.error(m_msg);
			m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
		} finally {
			try {
				if (session.isOpen()) {
					session.close();
				}
			} catch (Exception ex) {
				log.error("TID[" + m_threadID + "] : Exception : ", ex);
				m_msg = String.format("TID[" + m_threadID
						+ "] : Exception while Fetching Entries at table COM_ADDRESS_BOOK.  ErrMsg=%s at Line in Query=%d ",
						ex.getMessage(), fieldNo);
				log.error(m_msg);
				m_status.SetStatus(Constants.ERROR_OPENING_TABLE, m_msg);
			}
		}
		return m_status;
	}


}
