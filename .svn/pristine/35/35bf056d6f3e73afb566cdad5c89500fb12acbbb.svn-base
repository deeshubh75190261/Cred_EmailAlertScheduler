package com.credentek.fantailpm.service;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Service;

import com.credentek.fantailpm.core.Constants;

@Service
public class ThreadConfigService {

	@PersistenceContext
	EntityManager entityManager;

	final Logger log = LogManager.getLogger(ThreadConfigService.class);

	public int getCorePoolSize() {
		int size = 0;
		try (Session hibernateSession = entityManager.unwrap(Session.class)) {
			String sql = "select CORE_POOL_SIZE from COM_THREAD_MST where SERVICE_NAME=:SERVICE_NAME";
			Query<Integer> query = hibernateSession.createQuery(sql, Integer.class);
			query.setParameter("SERVICE_NAME", Constants.EMAILALERT);

			Integer result = query.uniqueResult();
			if (result != null) {
				size = result;
				log.info("getCorePoolSize:: " + size);
			} else {
				log.warn("getCorePoolSize:: No result found in the database.");
			}
		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		}
		return size;
	}

	public int getMaxPoolSize() {
		int size = 0;
		Session hibernateSession = null;
		Query query1 = null;
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String sql = "select MAX_POOL_SIZE from COM_THREAD_MST where SERVICE_NAME=:SERVICE_NAME ";
			query1 = hibernateSession.createQuery(sql);
			query1.setParameter("SERVICE_NAME", Constants.EMAILALERT);
			size = Integer.parseInt(query1.uniqueResult().toString());
			log.info("getMaxPoolSize:: " + size);

		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		} catch (Throwable e) {
			log.error("Throwable:: ", e);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}
			} catch (Exception ex) {
				log.error("Exception:: ", ex);
			}
		}
		return size;
	}

	public int getQueueCapacity() {
		int size = 0;
		Session hibernateSession = null;
		Query query1 = null;
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String sql = "select QUEUE_CAPACITY from COM_THREAD_MST where SERVICE_NAME=:SERVICE_NAME ";
			query1 = hibernateSession.createQuery(sql);
			query1.setParameter("SERVICE_NAME", Constants.EMAILALERT);
			size = Integer.parseInt(query1.uniqueResult().toString());
			log.info("getQueueCapacity:: " + size);
		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		} catch (Throwable e) {
			log.error("Throwable:: ", e);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}
			} catch (Exception ex) {
				log.error("Exception:: ", ex);
			}
		}
		return size;
	}

}
