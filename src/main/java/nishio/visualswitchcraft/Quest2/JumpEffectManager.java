package nishio.visualswitchcraft.Quest2;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.phys.Vec3;
import nishio.lazuli_lib.core.events.LazuliRenderEvents;

import java.util.ArrayList;
import java.util.List;

public class JumpEffectManager {
    public static List<JumpEffect> activeEffects = new ArrayList<>();
    public static boolean wasJumping = false;
    public static void addJumpEffect(Vec3 pos){
        activeEffects.add(new JumpEffect(pos));
    }

    public static void register(){
        ClientTickEvents.START_CLIENT_TICK.register(minecraft -> {
            for (int i = activeEffects.size() - 1; i >= 0; i--){
                if(!activeEffects.get(i).isAlive()){
                    activeEffects.remove(i);
                }
            }

            if (minecraft.player != null && minecraft.player.isJumping()){
                if (!wasJumping) addJumpEffect(minecraft.player.getPosition(0));
                wasJumping = true;
            } else {
                wasJumping = false;
            }

        });

        LazuliRenderEvents.registerRenderCallback(ctx -> {
            for (JumpEffect effect : activeEffects){
                effect.render(ctx);
            }
        });

    }
}
