package com.ksy.management.hr_service.config.provider;

import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceAware;

public class MessageSourceAwareImpl implements MessageSourceAware {

	@Override
	public void setMessageSource(MessageSource messageSource) {
		MessageSourceProvider.getInstance().setMessageSource(messageSource);
	}
}
