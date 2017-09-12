/**
 * Author: Andret
 * Copying and modifying allowed only keeping git link
 */
package eu.andret.captcha;

import java.util.ArrayList;
import java.util.List;

/**
 * The Class Captcha.
 */
public class Captcha {
	
	/** The text consists of {@link CaptchaChar} objects. */
	private final List<CaptchaChar> text = new ArrayList<CaptchaChar>();
	
	/** The padding between subsequent big characters. */
	private int padding;
	
	/** The replacement that tells what the character will be big chars build from. */
	private char replacement;
	
	/** The original text. */
	private String original = "";
	
	/**
	 * Instantiates a new captcha.
	 *
	 * @param text the original text
	 * @param padding the padding between subsequent chars
	 * @param replacement the replacement of building character
	 */
	public Captcha(String text, int padding, char replacement) {
		this.padding = padding;
		this.replacement = replacement;
		for (Character c : text.toCharArray()) {
			addSign(new CaptchaChar(c));
		}
	}
	
	/**
	 * Instantiates a new captcha.
	 *
	 * @param text the text
	 * @param replacement the replacement of building character
	 */
	public Captcha(String text, char replacement) {
		this(text, 2, replacement);
	}
	
	/**
	 * Instantiates a new captcha.
	 *
	 * @param text the original text
	 * @param padding the padding between subsequent chars
	 */
	public Captcha(String text, int padding) {
		this(text, padding, '#');
	}
	
	/**
	 * Instantiates a new captcha.
	 *
	 * @param text the original text
	 */
	public Captcha(String text) {
		this(text, 2, '#');
	}
	
	/**
	 * Sets the padding.
	 *
	 * @param padding the new padding between big characters
	 */
	public void setPadding(int padding) {
		this.padding = padding;
	}
	
	/**
	 * Sets the replacement.
	 *
	 * @param replacement the new replacement of building character
	 */
	public void setReplacement(char replacement) {
		this.replacement = replacement;
	}
	
	/**
	 * Gets the padding.
	 *
	 * @return the padding
	 */
	public int getPadding() {
		return padding;
	}
	
	/**
	 * Gets the replacement.
	 *
	 * @return the replacement
	 */
	public char getReplacement() {
		return replacement;
	}
	
	/**
	 * Adds the sign.
	 *
	 * @param s the s
	 */
	public void addSign(CaptchaChar s) {
		text.add(s);
		original += s.getChar();
	}
	
	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		String[] s = new String[5];
		for (int i = 0; i < 5; i++) {
			s[i] = "";
		}
		for (CaptchaChar sign : text) {
			for (int i = 0; i < 5; i++) {
				s[i] += sign.getBigChar()[i];
				for (int j = 0; j < padding; j++) {
					s[i] += " ";
				}
			}
		}
		String result = "";
		for (int i = 0; i < 5; i++) {
			result += s[i] + "\r";
		}
		return result.replace('#', replacement);
	}
	
	/**
	 * Gets the original text.
	 *
	 * @return the original text
	 */
	public String getOriginalText() {
		return original.toUpperCase();
	}
}
