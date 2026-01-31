package com.credentek.fantailpm.manager;

import java.util.HashMap;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ComGenParamMst{
	final static Logger log = LogManager.getLogger("ComGenParamMst");
	
	@PersistenceContext
	private EntityManager entityManager;
	
	char m_dirtyFlag ='\0';
	char m_dbFlag ='\0';
	String m_key;
	
	

	public ComGenParamMst() {
		super();
	}

	public ComGenParamMst(String p_tableName)
	{
	}

	public HashMap<String, String> GetParameterValue()
	{
		String sql="";
		Session session = null;
		Query query1 = null;
		List<Object[]> listquery1 = null;
		HashMap<String, String> hp = new HashMap<String, String>();
		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT PARAMETER_NAME,PARAMETER_VALUE FROM COM_GEN_PARAM_MST WHERE ACTIVE_FLAG='Y'";
			query1 = session.createQuery(sql);
			listquery1 = query1.getResultList();
			for(Object[] column : listquery1   ) {
				hp.put(String.valueOf(column[0]),String.valueOf(column[1]));
			}
		} catch (HibernateException ex) {
			log.error("HibernateException : ",ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		} catch (Throwable e) {
			log.error("Throwable:: ",e);
		} 
		return hp;
	}
}