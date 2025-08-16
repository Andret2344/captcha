/**
 * Author: Andret
 * Copying and modifying allowed only keeping git link
 */
package eu.andret.captcha;

/**
 * The Class CaptchaSign.
 */
public class CaptchaChar {
	/**
	 * The character.
	 */
	private final char character;

	/**
	 * The big character.
	 */
	private final String[] bigChar = new String[5];

	/**
	 * Instantiates a new captcha character.
	 *
	 * @param character the character to be converted into big character
	 */
	public CaptchaChar(final char character) {
		this.character = character;
		switch (character) {
			case 'a', 'A' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#####";
				bigChar[3] = "#   #";
				bigChar[4] = "#   #";
			}
			case 'b', 'B' -> {
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#### ";
				bigChar[3] = "#   #";
				bigChar[4] = "#### ";
			}
			case 'c', 'C' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#    ";
				bigChar[2] = "#    ";
				bigChar[3] = "#    ";
				bigChar[4] = " ### ";
			}
			case 'd', 'D' -> {
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#   #";
				bigChar[3] = "#   #";
				bigChar[4] = "#### ";
			}
			case 'e', 'E' -> {
				bigChar[0] = "#####";
				bigChar[1] = "#    ";
				bigChar[2] = "###  ";
				bigChar[3] = "#    ";
				bigChar[4] = "#####";
			}
			case 'f', 'F' -> {
				bigChar[0] = "#####";
				bigChar[1] = "#    ";
				bigChar[2] = "###  ";
				bigChar[3] = "#    ";
				bigChar[4] = "#    ";
			}
			case 'g', 'G' -> {
				bigChar[0] = " ####";
				bigChar[1] = "#    ";
				bigChar[2] = "#  ##";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
			}
			case 'h', 'H' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = "#####";
				bigChar[3] = "#   #";
				bigChar[4] = "#   #";
			}
			case 'i', 'I' -> {
				bigChar[0] = "#####";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "#####";
			}
			case 'j', 'J' -> {
				bigChar[0] = "#####";
				bigChar[1] = "    #";
				bigChar[2] = "    #";
				bigChar[3] = "    #";
				bigChar[4] = " ### ";
			}
			case 'k', 'K' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "#  # ";
				bigChar[2] = "##   ";
				bigChar[3] = "# #  ";
				bigChar[4] = "#  # ";
			}
			case 'l', 'L' -> {
				bigChar[0] = "#    ";
				bigChar[1] = "#    ";
				bigChar[2] = "#    ";
				bigChar[3] = "#    ";
				bigChar[4] = "#####";
			}
			case 'm', 'M' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "## ##";
				bigChar[2] = "# # #";
				bigChar[3] = "#   #";
				bigChar[4] = "#   #";
			}
			case 'n', 'N' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "##  #";
				bigChar[2] = "# # #";
				bigChar[3] = "#  ##";
				bigChar[4] = "#   #";
			}
			case 'o', 'O' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#   #";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
			}
			case 'p', 'P' -> {
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#### ";
				bigChar[3] = "#    ";
				bigChar[4] = "#    ";
			}
			case 'q', 'Q' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = "# # #";
				bigChar[3] = "#  ##";
				bigChar[4] = " ### ";
			}
			case 'r', 'R' -> {
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#### ";
				bigChar[3] = "# #  ";
				bigChar[4] = "#  # ";
			}
			case 's', 'S' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#    ";
				bigChar[2] = " ### ";
				bigChar[3] = "    #";
				bigChar[4] = " ### ";
			}
			case 't', 'T' -> {
				bigChar[0] = "#####";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
			}
			case 'u', 'U' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = "#   #";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
			}
			case 'v', 'V' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = " # # ";
				bigChar[3] = " # # ";
				bigChar[4] = "  #  ";
			}
			case 'w', 'W' -> {
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = "# # #";
				bigChar[3] = "## ##";
				bigChar[4] = "#   #";
			}
			case 'x', 'X' -> {
				bigChar[0] = "#   #";
				bigChar[1] = " # # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " # # ";
				bigChar[4] = "#   #";
			}
			case 'y', 'Y' -> {
				bigChar[0] = "#   #";
				bigChar[1] = " # # ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
			}
			case 'z', 'Z' -> {
				bigChar[0] = "#####";
				bigChar[1] = "   # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = "#####";
			}
			case '0' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "##  #";
				bigChar[2] = "# # #";
				bigChar[3] = "#  ##";
				bigChar[4] = " ### ";
			}
			case '1' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = " ##  ";
				bigChar[2] = "# #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "#####";
			}
			case '2' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#  # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = "#####";
			}
			case '3' -> {
				bigChar[0] = "#### ";
				bigChar[1] = "    #";
				bigChar[2] = "  ###";
				bigChar[3] = "    #";
				bigChar[4] = "#### ";
			}
			case '4' -> {
				bigChar[0] = "   # ";
				bigChar[1] = "  ## ";
				bigChar[2] = " # # ";
				bigChar[3] = "#####";
				bigChar[4] = "   # ";
			}
			case '5' -> {
				bigChar[0] = "#####";
				bigChar[1] = "#    ";
				bigChar[2] = "#### ";
				bigChar[3] = "    #";
				bigChar[4] = "#### ";
			}
			case '6' -> {
				bigChar[0] = " ##  ";
				bigChar[1] = "#    ";
				bigChar[2] = "#### ";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
			}
			case '7' -> {
				bigChar[0] = "#####";
				bigChar[1] = "   # ";
				bigChar[2] = " ### ";
				bigChar[3] = " #   ";
				bigChar[4] = "#    ";
			}
			case '8' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = " ### ";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
			}
			case '9' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = " ####";
				bigChar[3] = "    #";
				bigChar[4] = "  ## ";
			}
			case ' ' -> {
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
			}
			case ':' -> {
				bigChar[0] = "     ";
				bigChar[1] = "  #  ";
				bigChar[2] = "     ";
				bigChar[3] = "  #  ";
				bigChar[4] = "     ";
			}
			case ';' -> {
				bigChar[0] = "     ";
				bigChar[1] = "  #  ";
				bigChar[2] = "     ";
				bigChar[3] = "  #  ";
				bigChar[4] = " #   ";
			}
			case '`' -> {
				bigChar[0] = "##   ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
			}
			case '~' -> {
				bigChar[0] = "     ";
				bigChar[1] = " #   ";
				bigChar[2] = "# # #";
				bigChar[3] = "   # ";
				bigChar[4] = "     ";
			}
			case '!' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "     ";
				bigChar[4] = "  #  ";
			}
			case '@' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "# # #";
				bigChar[2] = "## ##";
				bigChar[3] = "# ###";
				bigChar[4] = " ##  ";
			}
			case '#' -> {
				bigChar[0] = " # # ";
				bigChar[1] = "#####";
				bigChar[2] = " # # ";
				bigChar[3] = "#####";
				bigChar[4] = " # # ";
			}
			case '$' -> {
				bigChar[0] = " ### ";
				bigChar[1] = "# #  ";
				bigChar[2] = " ### ";
				bigChar[3] = "  # #";
				bigChar[4] = " ### ";
			}
			case '%' -> {
				bigChar[0] = " #  #";
				bigChar[1] = "   # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = "#  # ";
			}
			case '^' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = " # # ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
			}
			case '&' -> {
				bigChar[0] = " ##  ";
				bigChar[1] = "#  # ";
				bigChar[2] = " ## #";
				bigChar[3] = "#  # ";
				bigChar[4] = "### #";
			}
			case '*' -> {
				bigChar[0] = "# # #";
				bigChar[1] = " ### ";
				bigChar[2] = "#####";
				bigChar[3] = " ### ";
				bigChar[4] = "# # #";
			}
			case '(' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = " #   ";
				bigChar[2] = " #   ";
				bigChar[3] = " #   ";
				bigChar[4] = "  #  ";
			}
			case ')' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = "   # ";
				bigChar[2] = "   # ";
				bigChar[3] = "   # ";
				bigChar[4] = "  #  ";
			}
			case '-' -> {
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = " ### ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
			}
			case '_' -> {
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "#####";
			}
			case '=' -> {
				bigChar[0] = "     ";
				bigChar[1] = " ### ";
				bigChar[2] = "     ";
				bigChar[3] = " ### ";
				bigChar[4] = "     ";
			}
			case '+' -> {
				bigChar[0] = "     ";
				bigChar[1] = "  #  ";
				bigChar[2] = " ### ";
				bigChar[3] = "  #  ";
				bigChar[4] = "     ";
			}
			case '[' -> {
				bigChar[0] = " ##  ";
				bigChar[1] = " #   ";
				bigChar[2] = " #   ";
				bigChar[3] = " #   ";
				bigChar[4] = " ##  ";
			}
			case ']' -> {
				bigChar[0] = "  ## ";
				bigChar[1] = "   # ";
				bigChar[2] = "   # ";
				bigChar[3] = "   # ";
				bigChar[4] = "  ## ";
			}
			case '{' -> {
				bigChar[0] = "  ## ";
				bigChar[1] = "  #  ";
				bigChar[2] = " #   ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  ## ";
			}
			case '}' -> {
				bigChar[0] = " ##  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "   # ";
				bigChar[3] = "  #  ";
				bigChar[4] = " ##  ";
			}
			case '\'' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
			}
			case '"' -> {
				bigChar[0] = " # # ";
				bigChar[1] = " # # ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
			}
			case ',' -> {
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "  #  ";
				bigChar[4] = " #   ";
			}
			case '.' -> {
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "  #  ";
			}
			case '<' -> {
				bigChar[0] = "     ";
				bigChar[1] = "  ###";
				bigChar[2] = "##   ";
				bigChar[3] = "  ###";
				bigChar[4] = "     ";
			}
			case '>' -> {
				bigChar[0] = "     ";
				bigChar[1] = "###  ";
				bigChar[2] = "   ##";
				bigChar[3] = "###  ";
				bigChar[4] = "     ";
			}
			case '/' -> {
				bigChar[0] = "   # ";
				bigChar[1] = "   # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = " #   ";
			}
			case '?' -> {
				bigChar[0] = "  ## ";
				bigChar[1] = "    #";
				bigChar[2] = "   # ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
			}
			case '|' -> {
				bigChar[0] = "  #  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
			}
			case '\\' -> {
				bigChar[0] = " #   ";
				bigChar[1] = " #   ";
				bigChar[2] = "  #  ";
				bigChar[3] = "   # ";
				bigChar[4] = "   # ";
			}
			default -> throw new IllegalStateException("Unexpected value: " + character);
		}
	}

	/**
	 * Gets the big character.
	 *
	 * @return the big character
	 */
	public String[] getBigChar() {
		return bigChar;
	}

	/**
	 * Gets the character.
	 *
	 * @return the character
	 */
	public char getChar() {
		return character;
	}
}
