/**
 * Author: Andret
 * Copying and modifying allowed only keeping git link
 */
package eu.andret.captcha;

/**
 * The Class CaptchaSign.
 */
public class CaptchaChar {
	
	/** The character. */
	private final char character;
	
	/** The big character. */
	private final String[] bigChar = new String[5];
	
	/**
	 * Instantiates a new captcha character.
	 *
	 * @param character the character to be converted into big character
	 */
	public CaptchaChar(char character) {
		this.character = character;
		switch (character) {
			case 'a':
			case 'A':
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#####";
				bigChar[3] = "#   #";
				bigChar[4] = "#   #";
				break;
			case 'b':
			case 'B':
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#### ";
				bigChar[3] = "#   #";
				bigChar[4] = "#### ";
				break;
			case 'c':
			case 'C':
				bigChar[0] = " ### ";
				bigChar[1] = "#    ";
				bigChar[2] = "#    ";
				bigChar[3] = "#    ";
				bigChar[4] = " ### ";
				break;
			case 'd':
			case 'D':
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#   #";
				bigChar[3] = "#   #";
				bigChar[4] = "#### ";
				break;
			case 'e':
			case 'E':
				bigChar[0] = "#####";
				bigChar[1] = "#    ";
				bigChar[2] = "###  ";
				bigChar[3] = "#    ";
				bigChar[4] = "#####";
				break;
			case 'f':
			case 'F':
				bigChar[0] = "#####";
				bigChar[1] = "#    ";
				bigChar[2] = "###  ";
				bigChar[3] = "#    ";
				bigChar[4] = "#    ";
				break;
			case 'g':
			case 'G':
				bigChar[0] = " ####";
				bigChar[1] = "#    ";
				bigChar[2] = "#  ##";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
				break;
			case 'h':
			case 'H':
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = "#####";
				bigChar[3] = "#   #";
				bigChar[4] = "#   #";
				break;
			case 'i':
			case 'I':
				bigChar[0] = "#####";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "#####";
				break;
			case 'j':
			case 'J':
				bigChar[0] = "#####";
				bigChar[1] = "    #";
				bigChar[2] = "    #";
				bigChar[3] = "    #";
				bigChar[4] = " ### ";
				break;
			case 'k':
			case 'K':
				bigChar[0] = "#   #";
				bigChar[1] = "#  # ";
				bigChar[2] = "##   ";
				bigChar[3] = "# #  ";
				bigChar[4] = "#  # ";
				break;
			case 'l':
			case 'L':
				bigChar[0] = "#    ";
				bigChar[1] = "#    ";
				bigChar[2] = "#    ";
				bigChar[3] = "#    ";
				bigChar[4] = "#####";
				break;
			case 'm':
			case 'M':
				bigChar[0] = "#   #";
				bigChar[1] = "## ##";
				bigChar[2] = "# # #";
				bigChar[3] = "#   #";
				bigChar[4] = "#   #";
				break;
			case 'n':
			case 'N':
				bigChar[0] = "#   #";
				bigChar[1] = "##  #";
				bigChar[2] = "# # #";
				bigChar[3] = "#  ##";
				bigChar[4] = "#   #";
				break;
			case 'o':
			case 'O':
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#   #";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
				break;
			case 'p':
			case 'P':
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#### ";
				bigChar[3] = "#    ";
				bigChar[4] = "#    ";
				break;
			case 'q':
			case 'Q':
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = "# # #";
				bigChar[3] = "#  ##";
				bigChar[4] = " ### ";
				break;
			case 'r':
			case 'R':
				bigChar[0] = "#### ";
				bigChar[1] = "#   #";
				bigChar[2] = "#### ";
				bigChar[3] = "# #  ";
				bigChar[4] = "#  # ";
				break;
			case 's':
			case 'S':
				bigChar[0] = " ### ";
				bigChar[1] = "#    ";
				bigChar[2] = " ### ";
				bigChar[3] = "    #";
				bigChar[4] = " ### ";
				break;
			case 't':
			case 'T':
				bigChar[0] = "#####";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
				break;
			case 'u':
			case 'U':
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = "#   #";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
				break;
			case 'v':
			case 'V':
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = " # # ";
				bigChar[3] = " # # ";
				bigChar[4] = "  #  ";
				break;
			case 'w':
			case 'W':
				bigChar[0] = "#   #";
				bigChar[1] = "#   #";
				bigChar[2] = "# # #";
				bigChar[3] = "## ##";
				bigChar[4] = "#   #";
				break;
			case 'x':
			case 'X':
				bigChar[0] = "#   #";
				bigChar[1] = " # # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " # # ";
				bigChar[4] = "#   #";
				break;
			case 'y':
			case 'Y':
				bigChar[0] = "#   #";
				bigChar[1] = " # # ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
				break;
			case 'z':
			case 'Z':
				bigChar[0] = "#####";
				bigChar[1] = "   # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = "#####";
				break;
			case '0':
				bigChar[0] = " ### ";
				bigChar[1] = "##  #";
				bigChar[2] = "# # #";
				bigChar[3] = "#  ##";
				bigChar[4] = " ### ";
				break;
			case '1':
				bigChar[0] = "  #  ";
				bigChar[1] = " ##  ";
				bigChar[2] = "# #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "#####";
				break;
			case '2':
				bigChar[0] = " ### ";
				bigChar[1] = "#  # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = "#####";
				break;
			case '3':
				bigChar[0] = "#### ";
				bigChar[1] = "    #";
				bigChar[2] = "  ###";
				bigChar[3] = "    #";
				bigChar[4] = "#### ";
				break;
			case '4':
				bigChar[0] = "   # ";
				bigChar[1] = "  ## ";
				bigChar[2] = " # # ";
				bigChar[3] = "#####";
				bigChar[4] = "   # ";
				break;
			case '5':
				bigChar[0] = "#####";
				bigChar[1] = "#    ";
				bigChar[2] = "#### ";
				bigChar[3] = "    #";
				bigChar[4] = "#### ";
				break;
			case '6':
				bigChar[0] = " ##  ";
				bigChar[1] = "#    ";
				bigChar[2] = "#### ";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
				break;
			case '7':
				bigChar[0] = "#####";
				bigChar[1] = "   # ";
				bigChar[2] = " ### ";
				bigChar[3] = " #   ";
				bigChar[4] = "#    ";
				break;
			case '8':
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = " ### ";
				bigChar[3] = "#   #";
				bigChar[4] = " ### ";
				break;
			case '9':
				bigChar[0] = " ### ";
				bigChar[1] = "#   #";
				bigChar[2] = " ####";
				bigChar[3] = "    #";
				bigChar[4] = "  ## ";
				break;
			case ' ':
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
				break;
			case ':':
				bigChar[0] = "     ";
				bigChar[1] = "  #  ";
				bigChar[2] = "     ";
				bigChar[3] = "  #  ";
				bigChar[4] = "     ";
				break;
			case ';':
				bigChar[0] = "     ";
				bigChar[1] = "  #  ";
				bigChar[2] = "     ";
				bigChar[3] = "  #  ";
				bigChar[4] = " #   ";
				break;
			case '`':
				bigChar[0] = "##   ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
				break;
			case '~':
				bigChar[0] = "     ";
				bigChar[1] = " #   ";
				bigChar[2] = "# # #";
				bigChar[3] = "   # ";
				bigChar[4] = "     ";
				break;
			case '!':
				bigChar[0] = "  #  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "     ";
				bigChar[4] = "  #  ";
				break;
			case '@':
				bigChar[0] = " ### ";
				bigChar[1] = "# # #";
				bigChar[2] = "## ##";
				bigChar[3] = "# ###";
				bigChar[4] = " ##  ";
				break;
			case '#':
				bigChar[0] = " # # ";
				bigChar[1] = "#####";
				bigChar[2] = " # # ";
				bigChar[3] = "#####";
				bigChar[4] = " # # ";
				break;
			case '$':
				bigChar[0] = " ### ";
				bigChar[1] = "# #  ";
				bigChar[2] = " ### ";
				bigChar[3] = "  # #";
				bigChar[4] = " ### ";
				break;
			case '%':
				bigChar[0] = " #  #";
				bigChar[1] = "   # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = "#  # ";
				break;
			case '^':
				bigChar[0] = "  #  ";
				bigChar[1] = " # # ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
				break;
			case '&':
				bigChar[0] = " ##  ";
				bigChar[1] = "#  # ";
				bigChar[2] = " ## #";
				bigChar[3] = "#  # ";
				bigChar[4] = "### #";
				break;
			case '*':
				bigChar[0] = "# # #";
				bigChar[1] = " ### ";
				bigChar[2] = "#####";
				bigChar[3] = " ### ";
				bigChar[4] = "# # #";
				break;
			case '(':
				bigChar[0] = "  #  ";
				bigChar[1] = " #   ";
				bigChar[2] = " #   ";
				bigChar[3] = " #   ";
				bigChar[4] = "  #  ";
				break;
			case ')':
				bigChar[0] = "  #  ";
				bigChar[1] = "   # ";
				bigChar[2] = "   # ";
				bigChar[3] = "   # ";
				bigChar[4] = "  #  ";
				break;
			case '-':
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = " ### ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
				break;
			case '_':
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "#####";
				break;
			case '=':
				bigChar[0] = "     ";
				bigChar[1] = " ### ";
				bigChar[2] = "     ";
				bigChar[3] = " ### ";
				bigChar[4] = "     ";
				break;
			case '+':
				bigChar[0] = "     ";
				bigChar[1] = "  #  ";
				bigChar[2] = " ### ";
				bigChar[3] = "  #  ";
				bigChar[4] = "     ";
				break;
			case '[':
				bigChar[0] = " ##  ";
				bigChar[1] = " #   ";
				bigChar[2] = " #   ";
				bigChar[3] = " #   ";
				bigChar[4] = " ##  ";
				break;
			case ']':
				bigChar[0] = "  ## ";
				bigChar[1] = "   # ";
				bigChar[2] = "   # ";
				bigChar[3] = "   # ";
				bigChar[4] = "  ## ";
				break;
			case '{':
				bigChar[0] = "  ## ";
				bigChar[1] = "  #  ";
				bigChar[2] = " #   ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  ## ";
				break;
			case '}':
				bigChar[0] = " ##  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "   # ";
				bigChar[3] = "  #  ";
				bigChar[4] = " ##  ";
				break;
			case '\'':
				bigChar[0] = "  #  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
				break;
			case '"':
				bigChar[0] = " # # ";
				bigChar[1] = " # # ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "     ";
				break;
			case ',':
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "  #  ";
				bigChar[4] = " #   ";
				break;
			case '.':
				bigChar[0] = "     ";
				bigChar[1] = "     ";
				bigChar[2] = "     ";
				bigChar[3] = "     ";
				bigChar[4] = "  #  ";
				break;
			case '<':
				bigChar[0] = "     ";
				bigChar[1] = "  ###";
				bigChar[2] = "##   ";
				bigChar[3] = "  ###";
				bigChar[4] = "     ";
				break;
			case '>':
				bigChar[0] = "     ";
				bigChar[1] = "###  ";
				bigChar[2] = "   ##";
				bigChar[3] = "###  ";
				bigChar[4] = "     ";
				break;
			case '/':
				bigChar[0] = "   # ";
				bigChar[1] = "   # ";
				bigChar[2] = "  #  ";
				bigChar[3] = " #   ";
				bigChar[4] = " #   ";
				break;
			case '?':
				bigChar[0] = "  ## ";
				bigChar[1] = "    #";
				bigChar[2] = "   # ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
				break;
			case '|':
				bigChar[0] = "  #  ";
				bigChar[1] = "  #  ";
				bigChar[2] = "  #  ";
				bigChar[3] = "  #  ";
				bigChar[4] = "  #  ";
				break;
			case '\\':
				bigChar[0] = " #   ";
				bigChar[1] = " #   ";
				bigChar[2] = "  #  ";
				bigChar[3] = "   # ";
				bigChar[4] = "   # ";
				break;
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
