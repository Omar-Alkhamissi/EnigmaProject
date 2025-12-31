/**
 * Program Name: EnigmaConstants.java
 * Purpose: Constants used in the Enigma simulator.
 * BASE CODE Coders: Eric Roberts and Jed Rembold, Willamette University, OR
 * 
 * PROJECT CODER(S): Omar Alkhamissi (Section 1) Student# 1193956
 * Date: 2025-07-16
 */

/**
 * Notes on the Enigma constants
 * -----------------------------
 * The early German Enigma machines include three rotors, which advance
 * at different speeds.  The rotor on the right is the "fast" rotor,
 * which advances on every keystroke.  The rotor in the middle is the
 * "medium" rotor, which advances when the fast rotor has made a
 * complete revolution.  The rotor at the left is the "slow" rotor,
 * which advances when the medium rotor has made a complete cycle.
 * 
 * The ROTOR_PERMUTATIONS array lists the three rotors from left to
 * right: the slow rotor, the medium rotor, and the fast rotor.
 *
 * Each rotor implements a letter-substitution cipher, which is
 * represented by a string of 26 uppercase letters that shows how
 * the letters in the alphabet are mapped to new letters as the
 * internal signal flows across the rotor from right to left.  For
 * example, the slow rotor corresponds to the following mapping
 * when it is in its initial position:
 *
 *    A B C D E F G H I J K L M N O P Q R S T U V W X Y Z
 *    E K M F L G D Q V Z N T O W Y H X U S P A I B R C J
 *
 * If the slow rotor is at an offset of 0, an A entering on the right
 * would leave as an E on the left.  If the rotor advanced so that B
 * is showing, then an A entering on the right would first be shifted
 * past the rotor by the offset (A->B), mapped through the permutation
 * (B->K), then unshifted back by the offset (K->J).
 */

public class EnigmaConstants 
{
    public static final String ALPHABET = "ABCDEFGHIJKLMNOPQRSTUVWXYZ";
    public static final int N_ROTORS = 3;

    public static final String[] ROTOR_PERMUTATIONS = {
        "EKMFLGDQVZNTOWYHXUSPAIBRCJ",  /* Permutation for slow  rotor (left)   */
        "AJDKSIRUXBLHWTMCQGZNPYFVOE",  /* Permutation for medium rotor (middle)*/
        "BDFHJLCPRTXVZNYEIWGAKMUSQO"   /* Permutation for fast  rotor (right)  */
    };

    public static final String REFLECTOR_PERMUTATION =
            "IXUHFEZDAOMTKQJWNSRLCYPBVG";
}//end class
