package nishio.visualswitchcraft.Quest3;

import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.world.phys.Vec3;
import nishio.lazuli_lib.core.miscellaneous.LazuliClock;
import nishio.lazuli_lib.core.shaders.LazuliDefaultShaders;
import nishio.lazuli_lib.core.world_rendering.LapisRenderer;
import nishio.lazuli_lib.core.world_rendering.LazuliBufferBuilder;
import nishio.lazuli_lib.core.world_rendering.LazuliRenderContext;
import nishio.lazuli_lib.core.world_rendering.LazuliVertex;
import nishio.visualswitchcraft.ModShaders;
import nishio.visualswitchcraft.VisualsAndWithcraft;

public class FallEffect {
    // When the effect started
    public long bornAtTick;
    // Where the effect started
    public Vec3 position;

    public FallEffect(Vec3 position){
        bornAtTick = LazuliClock.ticks();
        this.position = position;
    }

    public boolean isAlive(){
        return LazuliClock.ticks() - this.bornAtTick < 20;
    }

    public void render(LazuliRenderContext ctx){
        LazuliBufferBuilder bb = ctx.getLazuliBB(PrimitiveTopology.QUADS,ModShaders.FALL_EFFECT_SHADER);

        bb.setRenderSpace(this.position);

        float progress = (LazuliClock.lerpedTicks() - bornAtTick) / 20;
        double size = 0.3 + (1.0 - Math.pow(1.0 - progress, 4.0));

        bb.getRenderSpace().rotateAroundY((float) (1.0 - Math.pow(1.0 - progress, 2.0)) * -90f);

        LapisRenderer.setShaderColor(1.0, 1.0, 1.0, 1.0 - progress);

        //LapisRenderer.setShaderTexture("Texture", VisualsAndWithcraft.id("textures/jump_effect.png"));
        LapisRenderer.setUniform("progress", progress);

        float frameSize = 1f / 9f;
        int frame = (int) (9 * (1.0 - Math.pow(1.0 - progress, 2.0)));

        LazuliVertex v1 = new LazuliVertex().pos(-size, 0.1, -size).uv(0f,0f);
        LazuliVertex v2 = new LazuliVertex().pos( size, 0.1, -size).uv(1f,0f);
        LazuliVertex v3 = new LazuliVertex().pos( size, 0.1,  size).uv(1f,1f);
        LazuliVertex v4 = new LazuliVertex().pos(-size, 0.1,  size).uv(0f,1f);

        bb.addVertex(v1).addVertex(v2).addVertex(v3).addVertex(v4);

        for (float i = 1; i < 4; i++) {
            bb.drawAndReset();
            bb.getRenderSpace().rotateAroundY(10);
            LapisRenderer.setShaderColor(1.0, 1.0, 1.0, (1.0 - progress) / (1f + i));

            v1 = new LazuliVertex().pos(-size * (1 + (i * 0.15)), 0.1 + (progress * i * 0.6), -size * (1 + (i * 0.15))).uv(0f, 0f);
            v2 = new LazuliVertex().pos( size * (1 + (i * 0.15)), 0.1 + (progress * i * 0.6), -size * (1 + (i * 0.15))).uv(1f, 0f);
            v3 = new LazuliVertex().pos( size * (1 + (i * 0.15)), 0.1 + (progress * i * 0.6),  size * (1 + (i * 0.15))).uv(1f, 1f);
            v4 = new LazuliVertex().pos(-size * (1 + (i * 0.15)), 0.1 + (progress * i * 0.6),  size * (1 + (i * 0.15))).uv(0f, 1f);

            bb.addVertex(v1).addVertex(v2).addVertex(v3).addVertex(v4);
        }

        bb.draw();
    }

    public void renderPost(LazuliRenderContext ctx){
        float progress = (LazuliClock.lerpedTicks() - bornAtTick) / 20;

        ModShaders.IMPACT_FRAME_SHADER.setUniform("progress", progress);

        ModShaders.IMPACT_FRAME_SHADER.render();
    }

}
