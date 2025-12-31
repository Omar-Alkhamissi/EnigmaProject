/**
 * Program Name: EnigmaModel.java
 * Purpose: Back-end model for the Enigma simulator. Tracks key/lamp state,
 *          rotor settings, performs encryption, and notifies registered views.
 * NOTE: main() here launches the GUI (EnigmaView).
 * BASE CODE Coders: Eric Roberts and Jed Rembold, Willamette University, OR
 *
 * PROJECT CODER(S): Omar Alkhamissi (Section 1) Student# 1193956
 * Date: 2025-07-16
 */

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class EnigmaModel {
    /* Private instance variables */
    private ArrayList<EnigmaView> views;
    private Map<String,Boolean> keyState;   // key label -> down?   (Milestone #1)
    private Map<String,Boolean> lampState;  // lamp label -> on?    (Milestone #2)
    private EnigmaRotor[] rotors;           // [0]=slow (left), [1]=medium, [2]=fast (right) (Milestone #3)
    private int lastLampIndex = -1;         // track lit lamp so release can extinguish
    
    public EnigmaModel() {
        views = new ArrayList<EnigmaView>();
        keyState = new HashMap<String,Boolean>();
        lampState = new HashMap<String,Boolean>();
        // init alphabet states
        for (int i=0; i<26; i++) {
            String ch = Character.toString((char)('A'+i));
            keyState.put(ch, Boolean.FALSE);
            lampState.put(ch, Boolean.FALSE);
        }
        // build rotors from constants; default starting offset AAA
        rotors = new EnigmaRotor[EnigmaConstants.N_ROTORS];
        for (int i=0; i<EnigmaConstants.N_ROTORS; i++) {
            rotors[i] = new EnigmaRotor(EnigmaConstants.ROTOR_PERMUTATIONS[i]);
        }
    }
    
    /**
     * Adds a view to this model.
     * @param view The view being added
     */
    public void addView(EnigmaView view) {
        if (!views.contains(view)) {
            views.add(view);
        }
        notifyViews();
    }
    
    /**
     * Returns true if the specified key is currently down.
     * @param key The key label as a one-character string
     */
    public boolean isKeyDown(String key) {
        Boolean val = keyState.get(key.toUpperCase());
        return val != null && val.booleanValue();
    }
    
    /**
     * Returns true if the specified lamp is currently on.
     * @param lamp The lamp label as a one-character string
     */
    public boolean isLampOn(String lamp) {
        Boolean val = lampState.get(lamp.toUpperCase());
        return val != null && val.booleanValue();
    }
    
    /**
     * Called automatically by the view when the user presses a key.
     * @param key The key the user pressed as a one-character string
     */
    public void keyPressed(String key) {
        if (key == null || key.length() == 0) return;
        char ch = Character.toUpperCase(key.charAt(0));
        if (ch < 'A' || ch > 'Z') return;        // ignore non alphabet keys
        String s = Character.toString(ch);
        keyState.put(s, Boolean.TRUE);
        
        // Milestone #6: advance rotors before translating
        stepRotors();
        
        // Milestone #5: full encryption path
        int inIdx = ch - 'A';
        int outIdx = encrypt(inIdx);
        
        // Milestone #2 behavior (lamp): clear all then set mapped lamp
        clearLamps();
        lampState.put(Character.toString((char)('A'+outIdx)), Boolean.TRUE);
        lastLampIndex = outIdx;
        
        notifyViews();
    }
    
    /**
     * Called automatically by the view when the user releases a key.
     * @param key The key the user released as a one-character string
     */
    public void keyReleased(String key) {
        if (key == null || key.length()==0) return;
        char ch = Character.toUpperCase(key.charAt(0));
        if (ch < 'A' || ch > 'Z') return;        // ignore
        String s = Character.toString(ch);
        keyState.put(s, Boolean.FALSE);
        // when key released, lamp goes off
        if (lastLampIndex >=0) {
            lampState.put(Character.toString((char)('A'+lastLampIndex)), Boolean.FALSE);
            lastLampIndex = -1;
        }
        notifyViews();
    }
    
    /**
     * Called automatically by the view when the rotor at the specified
     * index (0-2) is clicked. Simply advance that rotor by 1.
     * @param index The index of the rotor that was clicked
     */
    public void rotorClicked(int index) {
        if (index <0 || index >= rotors.length) return;
        rotors[index].advance();
        notifyViews();
    }
    
    /** Return the letter currently showing in the rotor window at index. */
    public String getRotorLetter(int index) {
        if (index <0 || index >= rotors.length) return "?";
        return Character.toString(rotors[index].getWindowLetter());
    }
    
    /* -------------------- Private helpers -------------------- */
    
    /** Notify all registered views to repaint. */
    private void notifyViews() {
        for (EnigmaView v : views) {
            v.update();
        }
    }
    
    /** Turn all lamps off. */
    private void clearLamps() {
        for (int i=0; i<26; i++) {
            lampState.put(Character.toString((char)('A'+i)), Boolean.FALSE);
        }
    }
    
    /**
     * Advance fast rotor and propagate carries (odometer style).
     * rotors[2]=fast, [1]=medium, [0]=slow.
     */
    private void stepRotors() {
        rotors[2].advance();
        if (rotors[2].getOffset() == 0) {
            rotors[1].advance();
            if (rotors[1].getOffset() == 0) {
                rotors[0].advance();
            }
        }
    }
    
    /** Perform full Enigma encryption through 3 rotors + reflector. */
    private int encrypt(int idx) {
        int x = idx;
        // forward path R->L
        x = rotors[2].forward(x); // fast
        x = rotors[1].forward(x); // medium
        x = rotors[0].forward(x); // slow
        // reflector (no offset)
        x = reflect(x);
        // reverse path L->R
        x = rotors[0].backward(x); // slow
        x = rotors[1].backward(x); // medium
        x = rotors[2].backward(x); // fast
        return x;
    }
    
    /** Reflector mapping using constant permutation. */
    private int reflect(int idx) {
        char ch = EnigmaConstants.REFLECTOR_PERMUTATION.charAt(idx);
        return ch - 'A';
    }
    
    /* Main program */
    public static void main(String[] args) {
        EnigmaModel model = new EnigmaModel();
        EnigmaView view = new EnigmaView(model);
        model.addView(view);
    }
}
