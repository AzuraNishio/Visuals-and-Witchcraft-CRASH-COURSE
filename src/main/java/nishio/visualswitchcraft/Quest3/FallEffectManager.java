package nishio.visualswitchcraft.Quest3;

import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.minecraft.world.phys.Vec3;
import nishio.lazuli_lib.core.events.LazuliRenderEvents;

import java.util.ArrayList;
import java.util.List;

public class FallEffectManager {
    public static List<FallEffect> activeEffects = new ArrayList<>();

    public static boolean wasOnGround = false;
    public static double  lastFallDistance = 0;

    public static void addFallEffect(Vec3 pos){
        activeEffects.add(new FallEffect(pos));
    }

    public static void register(){
        ClientTickEvents.START_CLIENT_TICK.register(minecraft -> {
            for (int i = activeEffects.size() - 1; i >= 0; i--){
                if(!activeEffects.get(i).isAlive()){
                    activeEffects.remove(i);
                }
            }

            if (minecraft.player != null && minecraft.player.onGround()){
                if (!wasOnGround && lastFallDistance > 5) addFallEffect(minecraft.player.getPosition(0));
                wasOnGround = true;
            } else {
                if (minecraft.player != null) lastFallDistance = minecraft.player.fallDistance;
                wasOnGround = false;
            }

        });

        LazuliRenderEvents.registerRenderCallback(ctx -> {
            for (FallEffect effect : activeEffects){
                effect.render(ctx);
            }
        });

        LazuliRenderEvents.registerPostCallback(ctx -> {
            for (FallEffect effect : activeEffects){
                effect.renderPost(ctx);
            }
        });

    }
}
