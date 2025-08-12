package com.ksy.management.user_service.config.provider;

import org.springframework.context.ApplicationContext;

public class ApplicationContextProvider {
	private volatile static ApplicationContextProvider instance = null;

	private ApplicationContext applicationContext = null;

	public static ApplicationContextProvider getInstance() {
		if (ApplicationContextProvider.instance == null) {
			synchronized (ApplicationContextProvider.class) {
				if (ApplicationContextProvider.instance == null)
					ApplicationContextProvider.instance = new ApplicationContextProvider();
			}
		}
		return ApplicationContextProvider.instance;
	}

	public ApplicationContext getApplicationContext() {
		return this.applicationContext;
	}

	public void setApplicationContext(ApplicationContext applicationContext) {
		this.applicationContext = applicationContext;
	}

	public static Object getBean(String name) {
		return ApplicationContextProvider.getInstance().getApplicationContext().getBean(name);
	}

	public static <T> T getBean(Class<T> requiredType) {
		return ApplicationContextProvider.getInstance().getApplicationContext().getBean(requiredType);
	}
}
