package com.credentek.fantailpm.manager;

import java.util.List;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;
import com.credentek.fantailpm.hibernate.pojo.COM_ALERT_TEMPLATE_MST;

@Component
@Scope("prototype")
public class ComAlertTemplateMst {
	final static Logger log = LogManager.getLogger("ComAlertTemplateMst");

	@PersistenceContext
	private EntityManager entityManager;

	public ComAlertTemplateMst(String p_tableName) {
		String m_msg = "ComAlertTemplateMst::Constructor Table DB Connection Success";
		log.info(m_msg);
	}

	public ComAlertTemplateMst() {
	}

	public boolean GetEmailTemplateText(String l_bankID, String l_module, String l_functionCode, String l_eventID,
			COM_ALERT_TEMPLATE_MST ptrComAlertTemplateMstStruct) {
		log.info("INSIDE GetEmailTemplateText() for ALERT_TEMPLATE_ID :" + l_eventID + " FUNCTION_CODE "
				+ l_functionCode);
		String sql = "";
		Session session = null;
		session = entityManager.unwrap(Session.class);
		Query query = null;
		List<COM_ALERT_TEMPLATE_MST> list1 = null;
		boolean result = false;
		try {
			session = entityManager.unwrap(Session.class);
			sql = "FROM COM_ALERT_TEMPLATE_MST  WHERE ALERT_TEMPLATE_ID =:ALERT_TEMPLATE_ID AND FUNCTION_CODE=:FUNCTION_CODE";
			query = session.createQuery(sql);
			query.setParameter("ALERT_TEMPLATE_ID", l_eventID);
			query.setParameter("FUNCTION_CODE", l_functionCode);
			list1 = query.getResultList();
			for (COM_ALERT_TEMPLATE_MST com_alert_Obj : list1) {
				ptrComAlertTemplateMstStruct.setBANK_ID(com_alert_Obj.getBANK_ID());
				ptrComAlertTemplateMstStruct.setALERT_TEMPLATE_ID(com_alert_Obj.getALERT_TEMPLATE_ID());
				ptrComAlertTemplateMstStruct.setSMS_TEMPLATE_TEXT(com_alert_Obj.getSMS_TEMPLATE_TEXT());
				ptrComAlertTemplateMstStruct.setLANGUAGE_CODE(com_alert_Obj.getLANGUAGE_CODE());
				ptrComAlertTemplateMstStruct.setLANGUAGE_DESC(com_alert_Obj.getLANGUAGE_DESC());
				ptrComAlertTemplateMstStruct.setMODULE(com_alert_Obj.getMODULE());
				ptrComAlertTemplateMstStruct.setEMAIL_TEMPLATE_TEXT(com_alert_Obj.getEMAIL_TEMPLATE_TEXT());
				ptrComAlertTemplateMstStruct.setALERT_TEMPLATE_DESC(com_alert_Obj.getALERT_TEMPLATE_DESC());
				ptrComAlertTemplateMstStruct.setFUNCTION_CODE(com_alert_Obj.getFUNCTION_CODE());
				ptrComAlertTemplateMstStruct.setDO_NOT_SEND_SMS(com_alert_Obj.getDO_NOT_SEND_SMS());
				ptrComAlertTemplateMstStruct.setDO_NOT_SEND_EMAIL(com_alert_Obj.getDO_NOT_SEND_EMAIL());
				ptrComAlertTemplateMstStruct.setEMAIL_SUBJECT_TEXT(com_alert_Obj.getEMAIL_SUBJECT_TEXT());
				ptrComAlertTemplateMstStruct.setACTIVE_FLAG(com_alert_Obj.getACTIVE_FLAG());
				result = true;
			}
		} catch (Exception e) {
			log.error("Exception ", e);
		} catch (Throwable e) {
			log.error("Throwable ", e);
		}
		return result;
	}
}