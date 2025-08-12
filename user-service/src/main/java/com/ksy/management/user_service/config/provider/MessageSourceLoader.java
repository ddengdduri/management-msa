package com.ksy.management.user_service.config.provider;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Locale;
import java.util.Properties;

import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ObjectNode;
import com.ksy.management.domain.vo.ComboVo;

/**
 * this class is providing to find child message source with the given code
 *
 * @author rainbow
 *
 */
public class MessageSourceLoader extends ReloadableResourceBundleMessageSource {
	/**
	 * attempts to find the message list with given code
	 *
	 * @param code   it's for looking up in message source, if it's null, returns entire message list
	 * @param locale it's for getting message source based on language
	 * @return list of child message
	 */
	public List<ComboVo> getMessageList(String code, Locale locale) {
		List<ComboVo> result = new ArrayList<ComboVo>();
		PropertiesHolder holder = this.getMergedProperties(locale);
		Properties properties = holder.getProperties();

		for (String key : properties.stringPropertyNames()) {
			if (code == null || key.contains(code)) {
				result.add(new ComboVo(key.replace(code + ".", ""), properties.getProperty(key)));
			}
		}
		Collections.sort(result, new MessageSourceLoaderSort());
		return result;
	}

	/**
	 * attempts to find the message source as JSON type, it's used to get message source in client browser
	 *
	 * @param code   it's for looking up in message source, if it's null, returns entire message list
	 * @param locale it's for getting message source based on language
	 * @return string as JSON type
	 */
	public String getMessageSource(String code, Locale locale) {
		ObjectMapper mapper = new ObjectMapper();
		PropertiesHolder holder = this.getMergedProperties(locale);
		Properties properties = holder.getProperties();

		ObjectNode result = mapper.createObjectNode();
		for (String key : properties.stringPropertyNames()) {
			if (code == null || key.contains(code)) {
				getMessageSourceElement(mapper, result, (code == null ? key : key.substring(code.length() + 1, key.length())), properties.getProperty(key));
			}
		}
		return result.toString();
	}

	private void getMessageSourceElement(ObjectMapper mapper, ObjectNode parent, String key, String value) {
		String[] keys = key.split("\\.");

		if (keys.length == 1) {
			parent.put(key, value);
		} else {
			JsonNode element = parent.get(keys[0]);
			String subKey = key.substring(keys[0].length() + 1, key.length());

			if (element == null) {
				element = mapper.createObjectNode();
				getMessageSourceElement(mapper, (ObjectNode) element, subKey, value);
				parent.set(keys[0], element);
			} else
				getMessageSourceElement(mapper, (ObjectNode) element, subKey, value);
		}
	}
}