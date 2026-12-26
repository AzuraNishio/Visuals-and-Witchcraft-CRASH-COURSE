package nishio.visualswitchcraft.Quest1;

import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import net.minecraft.world.phys.Vec3;
import nishio.lazuli_lib.core.events.LazuliRenderEvents;
import nishio.lazuli_lib.core.miscellaneous.LazuliClock;
import nishio.lazuli_lib.core.shaders.LazuliDefaultShaders;
import nishio.lazuli_lib.core.world_rendering.LapisRenderer;
import nishio.lazuli_lib.core.world_rendering.LazuliBufferBuilder;
import nishio.lazuli_lib.core.world_rendering.LazuliVertex;
import nishio.lazuli_lib.core.world_rendering.Transform3D;
import nishio.visualswitchcraft.VisualsAndWithcraftClient;

public class CubeRenderer {
    public static void register(){
        // Runs EVERY RENDER TICK
        LazuliRenderEvents.registerRenderCallback(ctx -> {
            LazuliBufferBuilder bb = ctx.getLazuliBB(PrimitiveTopology.QUADS, LazuliDefaultShaders.POSITION_TEXTURE);
            // Displaces all rendering by 100 blocks Y
            bb.setRenderSpace(new Vec3(0, 100, 0));
            bb.getRenderSpace().rotateAroundY(LazuliClock.lerpedSeconds() * 10);
            bb.getRenderSpace().rotateAroundY(45);
            bb.getRenderSpace().rotateAroundX(45);

            LapisRenderer.setShaderTexture("Texture", VisualsAndWithcraftClient.id("textures/sidequest.png"));


            // Cube renderer - 8 vertices!

            LazuliVertex v1u = new LazuliVertex().pos(-1, 1, -1).uv(0f, 0f);
            LazuliVertex v2u = new LazuliVertex().pos( 1, 1, -1).uv(1f, 0f);
            LazuliVertex v3u = new LazuliVertex().pos( 1, 1,  1).uv(1f, 1f);
            LazuliVertex v4u = new LazuliVertex().pos(-1, 1,  1).uv(0f, 1f);

            LazuliVertex v1d = new LazuliVertex().pos(-1, -1, -1).uv(0f, 0f);
            LazuliVertex v2d = new LazuliVertex().pos( 1, -1, -1).uv(1f, 0f);
            LazuliVertex v3d = new LazuliVertex().pos( 1, -1,  1).uv(1f, 1f);
            LazuliVertex v4d = new LazuliVertex().pos(-1, -1,  1).uv(0f, 1f);

            // Y+ and Y- faces
            LapisRenderer.setShaderColor(1f, 1f, 0f, 1f);
            bb.addVertex(v1u).addVertex(v2u).addVertex(v3u).addVertex(v4u);
            bb.addVertex(v1d).addVertex(v2d).addVertex(v3d).addVertex(v4d);

            bb.drawAndReset();

            // Z+ and Z- faces
            LapisRenderer.setShaderColor(0f, 1f, 1f, 1f);
            bb.addVertex(v1u).addVertex(v2u).addVertex(v2d).addVertex(v1d);
            bb.addVertex(v3u).addVertex(v4u).addVertex(v4d).addVertex(v3d);

            bb.drawAndReset();

            // X+ and X- faces
            LapisRenderer.setShaderColor(1f, 0f, 1f, 1f);
            bb.addVertex(v2u).addVertex(v3u).addVertex(v3d).addVertex(v2d);
            bb.addVertex(v4u).addVertex(v1u).addVertex(v1d).addVertex(v4d);

            bb.draw();


        });
    }
}
