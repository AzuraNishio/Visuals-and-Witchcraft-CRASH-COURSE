#version 330
#extension GL_ARB_separate_shader_objects : require 


layout(std140) uniform LazuliCustomUniforms {
	float progress;
};



// Input image
uniform sampler2D InSampler;
/*uniform float progress;*/


layout(location = 0) in vec2 texCoord;

layout(location = 0) out vec4 fragColor;

float powerSmooth(float v, float power){
    return 1.0 - pow(1.0 - v, power);
}

void main(){
    vec2 uv = texCoord;
    uv -= 0.5;
    uv *= 0.5 + powerSmooth(progress, 3.0) * 0.5;
    uv += 0.5;

    vec4 col = texture(InSampler, uv);
    vec4 originalColor = col;

    col.rgb = 1.0 - col.rgb;

    // Contrast
    col.rgb -= 0.5;
    col.rgb *= 2.0;
    col.rgb += 0.5;

    col += min(5.0, 0.1 / progress);

    col = col;

    col += (fract(1.15 - progress) - 0.15) * 0.1 / abs(sin(2.0 + (progress * -2.0) + 10.0 * length(texCoord - 0.5)));


    fragColor = mix(col, originalColor, progress);
    //fragColor = originalColor;
}