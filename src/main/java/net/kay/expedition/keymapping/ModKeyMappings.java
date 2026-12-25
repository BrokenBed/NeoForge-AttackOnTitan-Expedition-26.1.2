package net.kay.expedition.keymapping;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.neoforged.neoforge.common.util.Lazy;
import org.lwjgl.glfw.GLFW;

public class ModKeyMappings {

    private static final KeyMapping KEY_MAPPING_RELOAD = new KeyMapping("key.expedition.reload",
            InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_R, KeyMapping.Category.GAMEPLAY);
    public static final Lazy<KeyMapping> PRESS_RELOAD = Lazy.of(() -> KEY_MAPPING_RELOAD);

    public static void register() {



    }

}
