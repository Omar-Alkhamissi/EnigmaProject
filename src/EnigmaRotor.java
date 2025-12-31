/**
 * Program Name: EnigmaRotor.java
 * Purpose: Model a single Enigma rotor: wiring permutation, current offset,
 *          forward (right-to-left) and backward (left-to-right) translation,
 *          and advance.
 * BASE CODE Coders: Eric Roberts and Jed Rembold, Willamette University, OR
 *
 * PROJECT CODER(S): Omar Alkhamissi (Section 1) Student# 1193956
 * Date: 2025-07-16
 */
 
public class EnigmaRotor {
    /* Instance variables */
    private final String wiring;      // 26-char permutation string (uppercase A-Z)
    private final int[] forwardMap;   // index->index mapping for R->L translation
    private final int[] backwardMap;  // inverse mapping for L->R translation
    private int offset;               // 0..25 : letter showing in window (0 == 'A')
    
    /**
     * Construct a rotor with the supplied permutation and offset 0 ('A').
     * @param perm 26-character uppercase permutation string.
     */
    public EnigmaRotor(String perm) {
        this(perm, 0);
    }
    
    /**
     * Construct a rotor with an explicit starting offset.
     * @param perm 26-character uppercase permutation string.
     * @param startOffset initial offset (0..25)
     */
    public EnigmaRotor(String perm, int startOffset) {
        wiring = perm.toUpperCase();
        forwardMap = new int[26];
        backwardMap = new int[26];
        for (int i = 0; i < 26; i++) {
            int mapped = wiring.charAt(i) - 'A';
            forwardMap[i] = mapped;
            backwardMap[mapped] = i;
        }
        offset = ((startOffset % 26) + 26) % 26;
    }
    
    /** Advance rotor by 1, wrapping at 26. */
    public void advance() {
        offset = (offset + 1) % 26;
    }
    
    /** Set rotor to explicit offset (0..25). */
    public void setOffset(int newOffset) {
        offset = ((newOffset % 26) + 26) % 26;
    }
    
    /** Return current offset. */
    public int getOffset() {
        return offset;
    }
    
    /** Return the window letter currently showing ('A'+offset). */
    public char getWindowLetter() {
        return (char)('A' + offset);
    }
    
    /**
     * Translate an input index (0..25) through this rotor in the forward
     * (right-to-left) direction, applying the rotor's current offset.
     */
    public int forward(int idx) {
        int shifted = (idx + offset) % 26;
        int mapped = forwardMap[shifted];
        return (mapped - offset + 26) % 26;
    }
    
    /**
     * Translate an input index (0..25) through this rotor in the reverse
     * (left-to-right) direction, applying the rotor's current offset.
     */
    public int backward(int idx) {
        int shifted = (idx + offset) % 26;
        int mapped = backwardMap[shifted];
        return (mapped - offset + 26) % 26;
    }
}
