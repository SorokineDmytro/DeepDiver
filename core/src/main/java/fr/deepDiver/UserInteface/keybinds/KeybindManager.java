package fr.deepDiver.UserInteface.keybinds;

import com.badlogic.gdx.Input;
import java.util.HashMap;
import java.util.Map;

public class KeybindManager {
    private final Map<String, Integer> keybinds = new HashMap<>();

    public KeybindManager() {
        keybinds.put("Up", Input.Keys.W);
        keybinds.put("Down", Input.Keys.S);
        keybinds.put("Left", Input.Keys.A);
        keybinds.put("Right", Input.Keys.D);

    }

    public int getKey(String action) {
        return keybinds.getOrDefault(action, Input.Keys.UNKNOWN);
    }

    public void setKey(String action, int keycode) {
        keybinds.put(action, keycode);
    }

    public Map<String, Integer> getAll() {
        return keybinds;
    }

    public String getKeyName(int keycode) {
        return Input.Keys.toString(keycode);
    }
}
