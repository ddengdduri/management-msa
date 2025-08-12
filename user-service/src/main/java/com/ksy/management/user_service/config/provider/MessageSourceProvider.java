package com.ksy.management.user_service.config.provider;

import java.util.List;
import java.util.Locale;

import org.springframework.context.MessageSource;
import org.springframework.context.MessageSourceResolvable;

import com.ksy.management.domain.vo.ComboVo;

public class MessageSourceProvider {
	private volatile static MessageSourceProvider instance = null;

	private MessageSource messageSource = null;

	public static MessageSourceProvider getInstance() {
		if (MessageSourceProvider.instance == null) {
			synchronized (MessageSourceProvider.class) {
				if (MessageSourceProvider.instance == null)
					MessageSourceProvider.instance = new MessageSourceProvider();
			}
		}
		return MessageSourceProvider.instance;
	}

	public MessageSource getMessageSource() {
		return this.messageSource;
	}

	public void setMessageSource(MessageSource messageSource) {
		this.messageSource = messageSource;
	}

	public static String getMessage(String code, Locale locale) {
		return MessageSourceProvider.getInstance().getMessageSource().getMessage(code, null, locale);
	}

	public static String getMessage(String code, Object[] argument, Locale locale) {
		return MessageSourceProvider.getInstance().getMessageSource().getMessage(code, argument, locale);
	}

	public static String getMessage(String code, Object[] argument, String defaultMessage, Locale locale) {
		return MessageSourceProvider.getInstance().getMessageSource().getMessage(code, argument, defaultMessage, locale);
	}

	public static String getMessage(MessageSourceResolvable resolvable, Locale locale) {
		return MessageSourceProvider.getInstance().getMessageSource().getMessage(resolvable, locale);
	}

	public static String getMessage(MessageSourceResolvable resolvable, String defaultMessage, Locale locale) {
		String result = MessageSourceProvider.getMessage(resolvable, locale);
		if (result == null)
			result = defaultMessage;
		return result;
	}

	public static List<ComboVo> getMessageList(String code, Locale locale) {
		MessageSourceLoader loader = ApplicationContextProvider.getBean(MessageSourceLoader.class);
		return loader.getMessageList(code, locale);
	}

	public static String getMessageSource(String code, Locale locale) {
		MessageSourceLoader loader = ApplicationContextProvider.getBean(MessageSourceLoader.class);
		return loader.getMessageSource(code, locale);
	}
}
