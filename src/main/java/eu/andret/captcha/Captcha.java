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

	/**
	 * The text consists of {@link CaptchaChar} objects.
	 */
	private final List<CaptchaChar> text = new ArrayList<>();

	/**
	 * The padding between subsequent big characters.
	 */
	private int padding;

	/**
	 * The replacement that tells what the character will be big chars build from.
	 */
	private char replacement;

	/**
	 * The original text.
	 */
	private String original = "";

	/**
	 * Instantiates a new captcha.
	 *
	 * @param text        the original text
	 * @param padding     the padding between subsequent chars
	 * @param replacement the replacement of building character
	 */
	public Captcha(final String text, final int padding, final char replacement) {
		this.padding = padding;
		this.replacement = replacement;
		text.chars()
				.mapToObj(char.class::cast)
				.map(CaptchaChar::new)
				.forEach(this::addSign);
	}

	/**
	 * Instantiates a new captcha.
	 *
	 * @param text        the text
	 * @param replacement the replacement of building character
	 */
	public Captcha(final String text, final char replacement) {
		this(text, 2, replacement);
	}

	/**
	 * Instantiates a new captcha.
	 *
	 * @param text    the original text
	 * @param padding the padding between subsequent chars
	 */
	public Captcha(final String text, final int padding) {
		this(text, padding, '#');
	}

	/**
	 * Instantiates a new captcha.
	 *
	 * @param text the original text
	 */
	public Captcha(final String text) {
		this(text, 2, '#');
	}

	/**
	 * Sets the padding.
	 *
	 * @param padding the new padding between big characters
	 */
	public void setPadding(final int padding) {
		this.padding = padding;
	}

	/**
	 * Sets the replacement.
	 *
	 * @param replacement the new replacement of building character
	 */
	public void setReplacement(final char replacement) {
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
	public void addSign(final CaptchaChar s) {
		text.add(s);
		original += s.getChar();
	}

	/*
	 * (non-Javadoc)
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		final String[] s = new String[5];
		for (int i = 0; i < 5; i++) {
			s[i] = "";
		}
		for (final CaptchaChar sign : text) {
			for (int i = 0; i < 5; i++) {
				s[i] += sign.getBigChar()[i];
				for (int j = 0; j < padding; j++) {
					s[i] += " ";
				}
			}
		}
		final StringBuilder result = new StringBuilder();
		for (int i = 0; i < 5; i++) {
			result.append(s[i]).append("\r");
		}
		return result.toString().replace('#', replacement);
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
