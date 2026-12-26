package nishio.visualswitchcraft;

import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import nishio.lazuli_lib.core.registry.LazuliShaderRegistry;
import nishio.lazuli_lib.core.shaders.LazuliShader;
import nishio.lazuli_lib.core.shaders.LazuliSimplePostShader;
import nishio.lazuli_lib.core.tools.LazuliShaderDevTools;

public class ModShaders {

    public static LazuliSimplePostShader IMPACT_FRAME_SHADER;
    public static LazuliShader FALL_EFFECT_SHADER;

    public static void register(){
        LazuliShaderDevTools.enableFastShaderReloading();
        IMPACT_FRAME_SHADER = new LazuliSimplePostShader(VisualsAndWithcraft.id("impact_frame")).register();
        FALL_EFFECT_SHADER = new LazuliShader(VisualsAndWithcraft.id("fall_effect"), VisualsAndWithcraft.id("fall_effect"), DefaultVertexFormat.POSITION_TEX).register();
        LazuliShaderRegistry.close();
    }
}
