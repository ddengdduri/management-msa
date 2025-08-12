package com.ksy.management.domain.vo; 

import java.io.Serializable;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class ComboVo implements Serializable {
  private static final long serialVersionUID = 6818602944149252975L;

	private String value;
	private String text;

	public ComboVo() {
	}

	public ComboVo(String value, String text) {
		this.value = value;
		this.text = text;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getText() {
		return text;
	}

	public void setText(String text) {
		this.text = text;
	}
}
